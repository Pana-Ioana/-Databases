import org.junit.Test;
import ro.scolalainformala.java.interfaces.ConnectionFactory;
import ro.scolalainformala.java.repo.RelationRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;

import static org.mockito.Mockito.*;

public class RelationRepositoryTest {
    @Test
    public void insertSetsFK() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString())).thenReturn(ps);

        RelationRepository repo = new RelationRepository(cf);
        repo.insert(1, 2);

        verify(ps).setInt(1, 1);
        verify(ps).setInt(2, 2);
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
        when(conn.prepareStatement(anyString())).thenThrow(new RuntimeException("DB error"));
    }
}
