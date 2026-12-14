package org.animalshelter.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.FosterFamily;
import org.controlsfx.control.SearchableComboBox;

public class FosterFamilyProfileController {
    private AnimalShelter model;
    private Animal selectedAnimal;
    private FosterFamily fosterFamily;

    @FXML
    private Label nameText;
    @FXML
    private Label addressText;
    @FXML
    private Label hasChildrenText;
    @FXML
    private Label hasAnimalText;
    @FXML
    private Label animalInCareText;
    @FXML
    private Label animalSpecieText;
    @FXML
    private Label animalDescription;
    @FXML
    private SearchableComboBox<Animal> assignAnimal;

    @FXML
    public void initialize() {
        assignAnimal.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && newValue != selectedAnimal) {
                selectedAnimal = newValue;
                assignAnimal();
                /*System.out.println(newValue.toString());*/
            }
        });
    }

    protected void setUpForAdoptionAnimals() {
        assignAnimal.setItems(FXCollections.observableArrayList(model.getUpForAdoptionAnimals()));
    }

    protected void setFosterFamily(FosterFamily fosterFamily) {
        this.fosterFamily = fosterFamily;
        nameText.setText(fosterFamily.getName());
        addressText.setText(fosterFamily.getAddress());
        hasChildrenText.setText(String.valueOf(fosterFamily.getHasChildren()));
        hasAnimalText.setText(String.valueOf(fosterFamily.getHasAnimal()));
        if (!fosterFamily.getHasAnimal()) {
            animalInCareText.setText(null);
            animalSpecieText.setText(null);
            animalDescription.setText(null);
        } else {
            animalInCareText.setText(String.valueOf(fosterFamily.getAnimalInCare().getAnimalID()));
            animalSpecieText.setText(fosterFamily.getAnimalInCare().getSpecies());
            animalDescription.setText(fosterFamily.getAnimalInCare().getDescription());
        }
    }

    @FXML
    private void assignAnimal() {
        if (selectedAnimal == null || fosterFamily == null) {
            return;
        } else if (fosterFamily.getHasAnimal()) {
            return;
        }
        fosterFamily.setAnimalInCare(selectedAnimal);
        fosterFamily.setHasAnimal(true);
        model.getUpForAdoptionAnimals().remove(selectedAnimal);
        selectedAnimal = null;
        setFosterFamily(fosterFamily);
        setUpForAdoptionAnimals();
    }

    @FXML
    private void removeAnimal() {
        model.getUpForAdoptionAnimals().add(fosterFamily.getAnimalInCare());
        fosterFamily.setAnimalInCare(null);
        fosterFamily.setHasAnimal(false);
        setFosterFamily(fosterFamily);
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }
}
    /*@FXML
    private SearchableComboBox<Animal> assignAnimal;

    @FXML
    public void initialize() {
        assignAnimal.setOnAction(this::setUpForAdoptionAnimals);
    }

    @FXML
    private void assignAnimal() {
        Animal selected = assignAnimal.getValue();
        if (selected == null) {
            return;
        }
        // Her har du det rigtige objekt fra upForAdoptionAnimals
        System.out.println("Tildeler " + selected);
    }

    private void setUpForAdoptionAnimals(ActionEvent event) {
        Animal selected = assignAnimal.getValue();
        if (selected != null) {
            System.out.println("Valgt: " + selected.getName() + " (id " + selected.getAnimalID() + ")");
        }
    }
    protected void setAnimals() {
        assignAnimal.setItems(FXCollections.observableArrayList(model.getUpForAdoptionAnimals()));
    }



    protected void setFosterFamily(FosterFamily fosterFamily) {
        nameText.setText(fosterFamily.getName());
        addressText.setText(fosterFamily.getAddress());
        hasChildrenText.setText(String.valueOf(fosterFamily.getHasChildren()));
        hasAnimalText.setText(String.valueOf(fosterFamily.getHasAnimal()));
        if (!fosterFamily.getHasAnimal()) {
            animalInCareText.setText(null);
            animalSpecieText.setText(null);
            animalDescription.setText(null);
        } else {
            animalInCareText.setText(String.valueOf(fosterFamily.getAnimalInCare().getAnimalID()));
            animalSpecieText.setText(fosterFamily.getAnimalInCare().getSpecies());
            animalDescription.setText(fosterFamily.getAnimalInCare().getDescription());
        }
    }

    @FXML
    private void removeAnimal() {

    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }*/
