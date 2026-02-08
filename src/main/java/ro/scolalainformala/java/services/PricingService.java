package ro.scolalainformala.java.services;
import ro.scolalainformala.java.interfaces.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PricingService {

    private final ConnectionFactory connectionFactory;

    public PricingService(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public void printPricesForEachRoom() throws Exception {

        String sql = """
            SELECT a.id, a.type, a.bed_type, rf.season, rf.value
            FROM accommodation a
            JOIN accommodation_room_fair_relation r
            ON r.accommodation_id = a.id
            JOIN room_fair rf
            ON rf.id = r.room_fair_id
            ORDER BY a.id, rf.season
            """;

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int currentRoom = -1;

            while (rs.next()) {
                int roomId = rs.getInt("id");

                if (roomId != currentRoom) {
                    currentRoom = roomId;
                    System.out.println("Room #" + roomId +
                                    " | type=" + rs.getString("type") +
                                    " | bed=" + rs.getString("bed_type")
                    );
                }

                System.out.println("   - " + rs.getString("season") +
                                ": " + rs.getDouble("value")
                );
            }
        }
    }
}


