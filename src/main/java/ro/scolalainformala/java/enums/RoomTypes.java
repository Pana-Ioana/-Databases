package ro.scolalainformala.java.enums;

public enum RoomTypes {
    SINGLE("Single"),
    DOUBLE("Double"),
    SUITE("Suite");

    private final String displayName;

    RoomTypes(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
