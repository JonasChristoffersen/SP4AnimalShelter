package org.animalshelter;

public enum JournalEntryType {
    DOCTORS_VISIT("Doctors visit"),
    PLAY_DATE("Play date");

    private  String type;

    JournalEntryType(String s) {
        this.type = s;
    }

    public String getType() {
        return type;
    }
}
