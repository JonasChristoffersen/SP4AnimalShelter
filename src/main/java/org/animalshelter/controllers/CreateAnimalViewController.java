package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CreateAnimalViewController {

    private AnimalShelter model;
    private DataManager dataManager;

    @FXML
    private ChoiceBox<String> animalType;
    @FXML
    private ChoiceBox<String> dogBreed;
    @FXML
    private TextField name;
    @FXML
    private TextField age;
    @FXML
    private TextField weight;
    @FXML
    private ChoiceBox<Boolean> childFriendly;
    private boolean isChildFriendly;
    @FXML
    private DatePicker checkInDateTime;
    @FXML
    private TextField cage;
    @FXML
    private ImageView profilePicture;
    @FXML
    private Button saveAnimal;
    @FXML
    private Label descriptionText;

    @FXML
    public void initialize() {
        animalType.getItems().addAll("Dog");

        childFriendly.getItems().addAll(true,false);

        checkInDateTime.setOnAction(e  -> {
            LocalDate date = checkInDateTime.getValue();
            System.err.println("Selected date: " + date);
        });

        animalType.setOnAction(this::getBreeds);
    }

    private void getBreeds(ActionEvent event){
        if (animalType.getValue().equals("Dog")){
            ArrayList<String> list = new ArrayList<>(model.getBreedMap().keySet());
            Collections.sort(list);
            dogBreed.getItems().addAll(list);
            dogBreed.getSelectionModel().selectedItemProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        String image = model.getBreedMap().get(newValue).getImagePath();
                        profilePicture.setImage(new Image(image));
                        String description = model.getBreedMap().get(newValue).getDescription();
                        descriptionText.setText(description);
                    }
            );
        }
    }

    @FXML
    public void saveButtonClick() {
        int animal_id = dataManager.getNextID();
        Animal dog = new Dog(name.getText(), Integer.parseInt(age.getText()), checkInDateTime.getValue(), Double.parseDouble(weight.getText()), childFriendly.getValue(), dogBreed.getValue(), animalType.getValue(), animal_id, model.getBreedMap().get(dogBreed.getValue()).getImagePath(), model.getBreedMap().get(dogBreed.getValue()).getDescription());
        model.getAnimals().add(dog);
        model.getAvailableAnimals().add(dog);
        dataManager.saveAnimal(dog);

    }



    public void setModel(AnimalShelter model) {
        this.model = model;
    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}