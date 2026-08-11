package io.github.lukex32.lifeos.core.user.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.lukex32.lifeos.core.user.model.User;

public class SqliteUserRepository implements UserRepository {

    private final Connection connection;

    public SqliteUserRepository(Connection connection) {
        this.connection = connection;
        createDatabaseIfNotExist();
    }

    private void createDatabaseIfNotExist() {
        String sql = """
                CREATE TABLE IF NOT EXISTS users(
                    id TEXT PRIMARY KEY,
                    username TEXT NOT NULL,
                    email TEXT NOT NULL,
                    createdAt TEXT NOT NULL,
                    lastLogIn TEXT
                )
                """;
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.execute();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to create users table", e);
        }
    }

    @Override
    public void save(User user) {
        String sql = """
                INSERT INTO users (id, username, email, createdAt, lastLogIn) VALUES (?, ?, ?, ?, ?)
                ON CONFLICT(id) DO UPDATE set username = excluded.username, email = excluded.email
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getId());
            stmt.setString(2, user.getUsername());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getCreatedAt().toString());
            if (user.getLastLogIn() == null) {
                stmt.setNull(5, java.sql.Types.VARCHAR);
            } else {
                stmt.setString(5, user.getLastLogIn().toString());
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save user " + user.getId(), e);
        }
    }

    @Override
    public Optional<User> findById(String id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to find user " + id, e);
        }
    }

    @Override
    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                users.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load users", e);
        }
        return users;
    }

    @Override
    public void delete(String id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to delete user " + id, e);
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        String lastLogInText = rs.getString("lastLogIn");
        LocalDateTime lastLogIn = (lastLogInText == null) ? null : LocalDateTime.parse(lastLogInText);
        return new User(rs.getString("id"), rs.getString("username"), rs.getString("email"),
                LocalDateTime.parse(rs.getString("createdAt")), lastLogIn);
    }
}
