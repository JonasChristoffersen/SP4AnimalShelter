package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.JournalEntry;

public class AnimalProfileController {
    AnimalShelter model;

    @FXML
    private Label nameText;
    @FXML
    private Label speciesText;
    @FXML
    private Label breedText;
    @FXML
    private Label ageText;
    @FXML
    private Label weightText;
    @FXML
    private Label isChildFriendlyText;
    @FXML
    private Label checkInDateText;
    @FXML
    private Label idText;
    @FXML
    private ImageView profilePicture;
    @FXML
    private Label description;
    @FXML
    private Label cage;
    @FXML
    private VBox journalEntries;

    protected void setAnimal(Animal animal) {
        nameText.setText(animal.getName());
        speciesText.setText(animal.getSpecies());
        breedText.setText(animal.getBreed());
        ageText.setText(String.valueOf(animal.getAge()));
        weightText.setText(String.valueOf(animal.getWeight()));
        isChildFriendlyText.setText(String.valueOf(animal.getIsChildFriendly()));
        checkInDateText.setText(String.valueOf(animal.getCheckIn()));
        idText.setText(String.valueOf(animal.getAnimalID()));
        profilePicture.setImage((animal.getImage()));
        description.setText(animal.getDescription());
        cage.setText(getCageForAnimal(animal));

    }

    @FXML
    private void goBack() {
        ViewController.goBack();
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }

    public String getCageForAnimal(Animal animal) {
        for (Cage cage : model.getCageHashMap().values()) {
            Animal occupant = cage.getOccupiedBy();
            if (occupant != null && occupant.getAnimalID() == animal.getAnimalID()) {
                return String.valueOf(cage.getCageID());
            }
        }
        return "Animal not in a cage";
    }

    @FXML
    protected void addJournalEntries(Animal animal) {
        journalEntries.getChildren().clear();
        for(JournalEntry j : model.getEntryMap().get(animal)) {
            HBox row = new HBox(10);
            row.getChildren().addAll(
                    new Label()
            );
            journalEntries.getChildren().add(row);
        }
    }



}