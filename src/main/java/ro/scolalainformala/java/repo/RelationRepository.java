package ro.scolalainformala.java.repo;

import ro.scolalainformala.java.interfaces.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RelationRepository {
    private final ConnectionFactory connectionFactory;

    public RelationRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public void insert(int accommodationId, int roomFairId) throws SQLException {
        String sql = """
            INSERT INTO accommodation_room_fair_relation(accommodation_id, room_fair_id)
            VALUES (?, ?)
            """;

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accommodationId);
            ps.setInt(2, roomFairId);

            ps.executeUpdate();
        }
    }
}
