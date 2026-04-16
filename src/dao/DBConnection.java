package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to manage PostgreSQL database connection.
 * Each call returns a fresh connection — always use try-with-resources in DAOs.
 * @author Group J
 */
public class DBConnection {

    // ── Change these to match YOUR PostgreSQL setup ──────────────
    private static final String URL      = "jdbc:postgresql://localhost:5432/PMIS_db";
    private static final String USER     = "postgres";
    private static final String PASSWORD = "Tounkarababa201";
    // ─────────────────────────────────────────────────────────────

    /**
     * Returns a new connection every call.
     * Always close with try-with-resources in DAOs.
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found! Add postgresql.jar to Libraries. " + e.getMessage());
        }
    }
}