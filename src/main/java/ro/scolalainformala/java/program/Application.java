package ro.scolalainformala.java.program;

import ro.scolalainformala.java.config.PostgresConnectionFactory;
import ro.scolalainformala.java.enums.BedTypes;
import ro.scolalainformala.java.enums.RoomTypes;
import ro.scolalainformala.java.enums.SeasonTypes;
import ro.scolalainformala.java.enums.randoms.Randomizer;
import ro.scolalainformala.java.repo.AccomodationRepository;
import ro.scolalainformala.java.repo.RelationRepository;
import ro.scolalainformala.java.repo.RoomFairRepository;
import ro.scolalainformala.java.services.BookingService;
import ro.scolalainformala.java.services.PricingService;

import java.sql.Connection;
import java.util.Random;
import java.util.Scanner;

public class Application {

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter database password: ");
        String password = scanner.nextLine();

        if (!isPasswordCorrect(password)) {
            System.out.println("Wrong password. Access denied.");
            return;
        }

        System.out.println("Connected to database.\n");

        try {
            startApplication(password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isPasswordCorrect(String password) {
        try {
            PostgresConnectionFactory factory = new PostgresConnectionFactory(password);

            Connection connection = factory.getConnection();
            connection.close();

            return true;
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return false;
        }
    }

    private void startApplication(String password) throws Exception {
        PostgresConnectionFactory connectionFactory = new PostgresConnectionFactory(password);

        AccomodationRepository accommodationRepository = new AccomodationRepository(connectionFactory);

        RoomFairRepository roomFairRepository = new RoomFairRepository(connectionFactory);

        RelationRepository relationRepository = new RelationRepository(connectionFactory);

        BookingService bookingService = new BookingService(accommodationRepository, roomFairRepository, relationRepository);

        PricingService pricingService = new PricingService(connectionFactory);
        for (int i = 0; i < 2; i++) {

            RoomTypes roomType = Randomizer.randomRoomType();
            BedTypes bedType = Randomizer.randomBedType();
            SeasonTypes season = Randomizer.randomSeason();

            String description = Randomizer.randomDescription();
            int maxGuests = Randomizer.randomMaxGuests();
            double price = Randomizer.randomPrice();

            bookingService.insertRoomWithPrice(
                    roomType.name().toLowerCase(),
                    bedType.name().toLowerCase(),
                    maxGuests,
                    description,
                    price,
                    season.name().toLowerCase()
            );
        }

        pricingService.printPricesForEachRoom();
    }
}
