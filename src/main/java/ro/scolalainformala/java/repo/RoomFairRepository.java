package ro.scolalainformala.java.repo;

import ro.scolalainformala.java.interfaces.ConnectionFactory;

import java.sql.*;

public class RoomFairRepository {
    private final ConnectionFactory connectionFactory;

    public RoomFairRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public int insert(double value, String season) throws SQLException {
        String sql = """
            INSERT INTO room_fair(value, season)
            VALUES (?, ?)
            """;

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDouble(1, value);
            ps.setString(2, season);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
