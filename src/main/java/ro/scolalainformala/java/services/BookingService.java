package ro.scolalainformala.java.services;

import ro.scolalainformala.java.repo.AccomodationRepository;
import ro.scolalainformala.java.repo.RelationRepository;
import ro.scolalainformala.java.repo.RoomFairRepository;

public class BookingService {
    private final AccomodationRepository accommodationRepository;
    private final RoomFairRepository roomFairRepository;
    private final RelationRepository relationRepository;

    public BookingService(AccomodationRepository accommodationRepository,
                          RoomFairRepository roomFairRepository,
                          RelationRepository relationRepository) {
        this.accommodationRepository = accommodationRepository;
        this.roomFairRepository = roomFairRepository;
        this.relationRepository = relationRepository;
    }

    public void insertRoomWithPrice(String type, String bedType, int maxGuests, String description, double price, String season) throws Exception {

        int accommodationId = accommodationRepository.insert(type, bedType, maxGuests, description);

        int roomFairId = roomFairRepository.insert(price, season);

        relationRepository.insert(accommodationId, roomFairId);
    }
}
