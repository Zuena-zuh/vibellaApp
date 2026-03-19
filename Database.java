package com.vibella;

import java.sql.*;

public class Database {
    private static final String URL = "jdbc:sqlite:vibella.db";

    public static void init() {
        try (Connection conn = DriverManager.getConnection(URL)) {
            if (conn != null) {
                Statement stmt = conn.createStatement();

                // Seller table
                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS sellers (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        username TEXT UNIQUE,
                        password TEXT,
                        sales INTEGER DEFAULT 0
                    );
                """);

                // Product table
                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS products (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        seller_id INTEGER,
                        name TEXT,
                        price REAL,
                        FOREIGN KEY(seller_id) REFERENCES sellers(id)
                    );
                """);

                // Demo seller
                PreparedStatement ps = conn.prepareStatement("""
                    INSERT OR IGNORE INTO sellers (username, password)
                    VALUES ('demo_seller', 'vibella123');
                """);
                ps.execute();

                System.out.println("✅ Database initialized successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
