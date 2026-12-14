package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.FosterFamily;

public class FosterFamilyProfileController {
    private AnimalShelter model;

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

    public void setModel(AnimalShelter model) {
        this.model = model;
    }

    //    protected void setAnimal(Animal animal) {
    //        nameText.setText(animal.getName());
    //        speciesText.setText(animal.getSpecies());
    //        breedText.setText(animal.getBreed());
    //        ageText.setText(String.valueOf(animal.getAge()));
    //        weightText.setText(String.valueOf(animal.getWeight()));
    //        isChildFriendlyText.setText(String.valueOf(animal.getIsChildFriendly()));
    //        checkInDateText.setText(String.valueOf(animal.getCheckIn()));
    //        idText.setText(String.valueOf(animal.getAnimalID()));
    //        profilePicture.setImage((animal.getImage()));
    //        description.setText(animal.getDescription());
    //        cage.setText(getCageForAnimal(animal));
    //
    //    }

}
