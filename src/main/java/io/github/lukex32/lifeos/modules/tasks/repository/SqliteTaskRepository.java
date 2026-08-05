package io.github.lukex32.lifeos.modules.tasks.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.lukex32.lifeos.modules.tasks.model.Task;

public class SqliteTaskRepository implements TaskRepository {

    private final Connection connection;

    public SqliteTaskRepository(Connection connection) {
        this.connection = connection;
        createDatabaseIfNotExist();
    }

    private void createDatabaseIfNotExist() {
        String sql = """
                CREATE TABLE IF NOT EXISTS tasks (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                completed INTEGER NOT NULL DEFAULT 0
                )
                """;
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.execute();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to create tasks table", e);
        }
    }

    @Override
    public void save(Task task) {
        String sql = """
                INSERT INTO tasks (id, title, completed) VALUES (?, ?, ?)
                ON CONFLICT(id) DO UPDATE SET title = excluded.title, completed = excluded.completed
                """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, task.getId());
            stmt.setString(2, task.getTitle());
            stmt.setInt(3, task.isCompleted() ? 1 : 0);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save task " + task.getId(), e);
        }
    }

    @Override
    public Optional<Task> findById(String id) {
        String sql = "SELECT id, title, completed FROM tasks WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to find task " + id, e);
        }
    }

    @Override
    public List<Task> findAll() {
        String sql = "SELECT id, title, completed FROM tasks";
        List<Task> tasks = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                tasks.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load tasks", e);
        }
        return tasks;
    }

    @Override
    public void delete(String id) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to delete task " + id, e);
        }
    }

    private Task mapRow(ResultSet rs) throws SQLException {
        return new Task(rs.getString("id"), rs.getString("title"), rs.getInt("completed") == 1);
    }

}
