package ro.scolalainformala.java.config;

public class DbConfig {
    private DbConfig() {}

    public static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5433/postgres");

    public static final String USER = System.getenv().getOrDefault("DB_USER", "postgres");

}
