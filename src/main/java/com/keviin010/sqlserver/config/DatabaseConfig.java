package com.keviin010.sqlserver.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Abre conexiones utilizando exclusivamente variables de entorno. */
public final class DatabaseConfig {
    private DatabaseConfig() { }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(required("DB_URL"), required("DB_USER"), required("DB_PASSWORD"));
    }

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Falta la variable de entorno " + name);
        }
        return value;
    }
}
