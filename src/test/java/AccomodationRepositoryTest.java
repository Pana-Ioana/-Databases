import org.junit.Test;
import ro.scolalainformala.java.interfaces.ConnectionFactory;
import ro.scolalainformala.java.repo.AccomodationRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class AccomodationRepositoryTest {
    @Test
    public void insertUsingPreparedStatement() throws Exception {
        ConnectionFactory cf = mock(ConnectionFactory.class);
        Connection conn = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        when(cf.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString(), eq(Statement.RETURN_GENERATED_KEYS))).thenReturn(ps);
        when(ps.getGeneratedKeys()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt(1)).thenReturn(10);

        AccomodationRepository repo = new AccomodationRepository(cf);
        repo.insert("studio", "queen", 2, "cozy");

        verify(ps).setString(1, "studio");
        verify(ps).setString(2, "queen");
        verify(ps).setInt(3, 2);
        verify(ps).setString(4, "cozy");
        verify(ps).executeUpdate();
        verify(ps).getGeneratedKeys();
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
