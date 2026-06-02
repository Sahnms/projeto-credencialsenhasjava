package br.com.cofre.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    private DatabaseInitializer() {
    }

    public static void initialize() {
        try {
            Files.createDirectories(Path.of("data"));
            try (Connection connection = ConnectionFactory.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.execute("""
                        CREATE TABLE IF NOT EXISTS credenciais (
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                            tipo TEXT NOT NULL,
                            titulo TEXT NOT NULL,
                            usuario TEXT NOT NULL,
                            senha_criptografada TEXT NOT NULL,
                            campo_principal TEXT NOT NULL,
                            campo_secundario TEXT
                        )
                        """);
            }
        } catch (IOException | SQLException e) {
            throw new IllegalStateException("Nao foi possivel inicializar o banco de dados.");
        }
    }
}
