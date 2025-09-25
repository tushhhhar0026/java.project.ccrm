package edu.ccrm.domain;

public enum Semester {
    SPRING("Spring"),
    SUMMER("Summer"),
    FALL("Fall"),
    WINTER("Winter");

    private final String displayName;

    Semester(String displayName) { // Enum with constructor
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}