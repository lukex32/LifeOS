package io.github.lukex32.lifeos.core.db;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private final Connection connection;

    public Database(Path dbFile) {
        try {
            Files.createDirectories(dbFile.getParent());
            this.connection = DriverManager.getConnection("jdbc:sqlite:" + dbFile);
        } catch (IOException | SQLException e) {
            throw new IllegalStateException("Failed to open database at " + dbFile, e);
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new IllegalStateException("Failde to close database", e);
        }
    }
}
