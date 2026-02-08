package ro.scolalainformala.java.config;

import ro.scolalainformala.java.interfaces.ConnectionFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgresConnectionFactory implements ConnectionFactory {
    private final String password;

    public PostgresConnectionFactory(String password) {
        this.password = password;
    }
    @Override
    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL JDBC Driver not found in classpath.", e);
        }

        return DriverManager.getConnection(DbConfig.URL, DbConfig.USER, password);
    }
}
