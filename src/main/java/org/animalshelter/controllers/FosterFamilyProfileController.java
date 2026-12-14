package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.FosterFamily;
import org.controlsfx.control.SearchableComboBox;

import java.util.ArrayList;
import java.util.Collections;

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
    @FXML
    private SearchableComboBox<String> assignAnimal;

    @FXML
    public void initialize() {
        assignAnimal.setOnAction(this::setUpForAdoptionAnimals);
    }

    private void setUpForAdoptionAnimals(ActionEvent event) {

            assignAnimal.showingProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        if (newValue != true) {
                            String animal = assignAnimal.getValue();
                            if (value != null) {
                                System.out.println(value);
                            }
                        }
                    }
            );
    }
    protected void setAnimals() {
        ArrayList<String> list = new ArrayList<>();
        for(Animal a : model.getUpForAdoptionAnimals()) {
            list.add(a.toString());
        }
        Collections.sort(list);
        assignAnimal.getItems().addAll(list);
    }


/*    private void getBreeds(ActionEvent event){
        if (animalType.getValue().equals("Dog")){
            ArrayList<String> list = new ArrayList<>(model.getBreedMap().keySet());
            Collections.sort(list);
            dogBreed.getItems().addAll(list);
            dogBreed.showingProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        if (newValue != true) {
                            String value = dogBreed.getValue();
                            if (value != null) {
                                System.out.println(value);
                                String image = model.getBreedMap().get(value).getImagePath();
                                profilePicture.setImage(new Image(image));
                                String description = model.getBreedMap().get(value).getDescription();
                                descriptionText.setText(description);
                            }
                        }
                    }
            );

        }
    }*/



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
    private void assignAnimal() {

    }

    @FXML
    private void removeAnimal() {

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
