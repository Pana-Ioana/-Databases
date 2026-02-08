package ro.scolalainformala.java.enums;

public enum BedTypes {
    SINGLE("Single"),
    DOUBLE("Double"),
    QUEEN("Queen"),
    KING("King");

    private final String displayName;
    BedTypes(String displayName) {
        this.displayName = displayName;
    }
}
