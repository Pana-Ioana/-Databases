import org.junit.Test;
import ro.scolalainformala.java.repo.AccomodationRepository;
import ro.scolalainformala.java.repo.RelationRepository;
import ro.scolalainformala.java.repo.RoomFairRepository;
import ro.scolalainformala.java.services.BookingService;

import static org.mockito.Mockito.*;

public class BookingServiceTest {

    @Test
    public void insertRoomWithPrice() throws Exception{
        AccomodationRepository accRepo = mock(AccomodationRepository.class);
        RoomFairRepository fairRepo = mock(RoomFairRepository.class);
        RelationRepository relRepo = mock(RelationRepository.class);

        when(accRepo.insert("studio", "queen", 2, "cozy")).thenReturn(1);
        when(fairRepo.insert(250.0, "summer")).thenReturn(2);

        BookingService service = new BookingService(accRepo, fairRepo, relRepo);

        service.insertRoomWithPrice(
                "studio", "queen", 2, "cozy",
                250.0, "summer"
        );

        verify(accRepo).insert("studio", "queen", 2, "cozy");
        verify(fairRepo).insert(250.0, "summer");
        verify(relRepo).insert(1, 2);
        verifyNoMoreInteractions(accRepo, fairRepo, relRepo);
    }

    @Test
    public void roomFairInsertionFails() throws Exception{
        AccomodationRepository accRepo = mock(AccomodationRepository.class);
        RoomFairRepository fairRepo = mock(RoomFairRepository.class);
        RelationRepository relRepo = mock(RelationRepository.class);

        when(accRepo.insert("studio", "queen", 2, "cozy")).thenReturn(1);
        when(fairRepo.insert(250.0, "summer")).thenThrow(new RuntimeException("DB error"));

        BookingService service = new BookingService(accRepo, fairRepo, relRepo);

        try {
            service.insertRoomWithPrice(
                    "studio", "queen", 2, "cozy",
                    250.0, "summer"
            );
        } catch (RuntimeException e) {}

        verify(accRepo).insert("studio", "queen", 2, "cozy");
        verify(fairRepo).insert(250.0, "summer");
        verifyNoMoreInteractions(accRepo, fairRepo, relRepo);
    }

    @Test
    public void relationInsertionFails() throws Exception {
        AccomodationRepository accRepo = mock(AccomodationRepository.class);
        RoomFairRepository fairRepo = mock(RoomFairRepository.class);
        RelationRepository relRepo = mock(RelationRepository.class);

        when(accRepo.insert("studio", "queen", 2, "cozy")).thenReturn(1);
        when(fairRepo.insert(250.0, "summer")).thenReturn(2);
        doThrow(new RuntimeException("DB error")).when(relRepo).insert(1, 2);

        BookingService service = new BookingService(accRepo, fairRepo, relRepo);

        try {
            service.insertRoomWithPrice(
                    "studio", "queen", 2, "cozy",
                    250.0, "summer"
            );
        } catch (RuntimeException e) {
        }

        verify(accRepo).insert("studio", "queen", 2, "cozy");
        verify(fairRepo).insert(250.0, "summer");
        verify(relRepo).insert(1, 2);
        verifyNoMoreInteractions(accRepo, fairRepo, relRepo);
    }

}

