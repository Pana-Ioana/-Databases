package ro.scolalainformala.java.enums.randoms;

import ro.scolalainformala.java.enums.BedTypes;
import ro.scolalainformala.java.enums.RoomTypes;
import ro.scolalainformala.java.enums.SeasonTypes;

import java.util.Random;

public class Randomizer {
    private static final Random RANDOM = new Random();

    private static final String[] DESCRIPTIONS = {
            "cozy and modern room",
            "spacious room with city view",
            "comfortable and elegant",
            "perfect for a relaxing stay",
            "bright room with balcony"
    };

    public static RoomTypes randomRoomType() {
        RoomTypes[] values = RoomTypes.values();
        return values[RANDOM.nextInt(values.length)];
    }

    public static BedTypes randomBedType() {
        BedTypes[] values = BedTypes.values();
        return values[RANDOM.nextInt(values.length)];
    }

    public static SeasonTypes randomSeason() {
        SeasonTypes[] values = SeasonTypes.values();
        return values[RANDOM.nextInt(values.length)];
    }

    public static String randomDescription() {
        return DESCRIPTIONS[RANDOM.nextInt(DESCRIPTIONS.length)];
    }

    public static int randomMaxGuests() {
        return RANDOM.nextInt(4) + 1;
    }

    public static double randomPrice() {
        return 150 + RANDOM.nextInt(351);
    }
}
