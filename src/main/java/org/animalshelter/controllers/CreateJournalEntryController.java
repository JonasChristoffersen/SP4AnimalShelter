package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import org.animalshelter.*;
import org.controlsfx.control.SearchableComboBox;

import java.util.ArrayList;

public class CreateJournalEntryController {
    private AnimalShelter model;
    private Session session;


    @FXML
    private SearchableComboBox<String> typeBox;
    @FXML
    private SearchableComboBox<Animal> animalBox;
    @FXML
    private TextArea textField;
    @FXML
    private DatePicker date;


    public void setAnimals() {
        for(Animal a : model.getAnimals()) {
            animalBox.getItems().add(a);
        }
    }

    public void setTypes() {
        for(JournalEntryType j : JournalEntryType.values()) {
            typeBox.getItems().add(j.getType());
        }
    }

    @FXML
    public void saveJournalEntry() {
        JournalEntry journalEntry = new JournalEntry(animalBox.getValue(), session.getCurrentEmployee(), textField.getText(), typeBox.getValue(), date.getValue());
        if(!model.getEntryMap().containsKey(animalBox.getValue())) {
            ArrayList<JournalEntry> journalEntries = new ArrayList<>();
            model.getEntryMap().put(animalBox.getValue(), journalEntries);
        }
        model.getEntryMap().get(animalBox.getValue()).add(journalEntry);
        ViewController.showAnimalProfile(animalBox.getValue());
    }


    public void setModel(AnimalShelter model) {
        this.model = model;
    }

    public void setSession(Session session) {
        this.session = session;
    }
}
