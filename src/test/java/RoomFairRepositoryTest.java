import org.junit.Test;
import ro.scolalainformala.java.interfaces.ConnectionFactory;
import ro.scolalainformala.java.repo.RoomFairRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.mockito.Mockito.*;

public class RoomFairRepositoryTest {
    @Test
    public void insertSetsParams() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString(), eq(Statement.RETURN_GENERATED_KEYS))).thenReturn(ps);
        when(ps.getGeneratedKeys()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt(1)).thenReturn(5);

        RoomFairRepository repo = new RoomFairRepository(cf);
        repo.insert(300.0, "winter");

        verify(ps).setDouble(1, 300.0);
        verify(ps).setString(2, "winter");
        verify(ps).executeUpdate();
        verify(ps).close();
        verify(conn).close();
    }

    @Test
    public void insertConnectionFails() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        when(cf.getConnection()).thenThrow(new RuntimeException("DB error"));
    }

    @Test
    public void insertPreparedStatementFails() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString(), eq(Statement.RETURN_GENERATED_KEYS))).thenThrow(new RuntimeException("DB error"));
    }
}
