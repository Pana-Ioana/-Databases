package ro.scolalainformala.java.repo;

import ro.scolalainformala.java.interfaces.ConnectionFactory;

import java.sql.*;

public class AccomodationRepository {

    private final ConnectionFactory connectionFactory;

    public AccomodationRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public int insert(String type, String bedType, int maxGuests, String description) throws SQLException {
        String sql = """
                INSERT INTO accommodation(type, bed_type, max_guests, description)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, type);
            ps.setString(2, bedType);
            ps.setInt(3, maxGuests);
            ps.setString(4, description);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
