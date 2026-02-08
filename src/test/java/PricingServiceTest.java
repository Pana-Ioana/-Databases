import org.junit.Test;
import ro.scolalainformala.java.interfaces.ConnectionFactory;
import ro.scolalainformala.java.services.PricingService;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

public class PricingServiceTest {
    @Test
    public void printPricesForEachRoom() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(true, false);
        when(rs.getInt("id")).thenReturn(1);
        when(rs.getString("type")).thenReturn("studio");
        when(rs.getString("bed_type")).thenReturn("queen");
        when(rs.getString("season")).thenReturn("summer");
        when(rs.getDouble("value")).thenReturn(250.0);

        PricingService service = new PricingService(cf);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        service.printPricesForEachRoom();

        String printed = out.toString();
        assertTrue(printed.contains("Room #1"));
        assertTrue(printed.contains("summer"));
        assertTrue(printed.contains("250.0"));
    }

    @Test
    public void printPricesForEachRoomPreparedStatementFails() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString())).thenThrow(new RuntimeException("DB error"));
    }
}
