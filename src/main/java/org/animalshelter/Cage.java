package org.animalshelter;

import java.time.LocalDateTime;

public class Cage {
    private String cageSize;
    private String cageType;
    private int cageID = 0;
    private boolean isAvailable;
    private Animal occupiedBy;
    private static int count = 1;

    public Cage(String cageSize, String cageType) {
        this.cageSize = cageSize;
        this.cageType = cageType;
        cageID = count;
        count++;
        this.isAvailable = true;
        this.occupiedBy = null;
    }

    public int getCageID() {
        return cageID;
    }

    public void toggleAvailable() {
        isAvailable = !isAvailable;
    }

    public String getCageSize() {
        return cageSize;
    }

    public String getCageType() {
        return cageType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Animal getOccupiedBy() {
        return occupiedBy;
    }
}
