package ro.scolalainformala.java.enums;

public enum SeasonTypes {
    WINTER("Winter"),
    SPRING("Spring"),
    SUMMER("Summer"),
    FALL("Fall");

    private final String displayName;

    SeasonTypes(String displayName) {
        this.displayName = displayName;
    }
}
