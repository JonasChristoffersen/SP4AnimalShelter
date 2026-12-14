package org.animalshelter;

import java.time.LocalDate;

public class JournalEntry {
    private Animal animal;
    private Employee employee;
    private String description;
    private String journalEntryType;
    private LocalDate date;


    public JournalEntry(Animal animal, Employee employee, String description, String journalEntryType, LocalDate date) {
        this.animal = animal;
        this.employee = employee;
        this.description = description;
        this.journalEntryType = journalEntryType;
        this.date = date;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Employee getEmployee() {
        return employee;
    }

    public String getDescription() {
        return description;
    }

    public String getJournalEntryType() {
        return journalEntryType;
    }

    public LocalDate getDate() {
        return date;
    }
}
