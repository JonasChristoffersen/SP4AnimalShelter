package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.*;

import java.time.LocalDate;

public class CreateAnimalViewController {

    private DogAPIClient dogAPI = new DogAPIClient();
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
    public void initialize() {
        animalType.getItems().addAll("Dog");

        childFriendly.getItems().addAll(true,false);

        checkInDateTime.setOnAction(e  -> {
            LocalDate date = checkInDateTime.getValue();
            System.err.println("Selected date: " + date);
        });

        dogBreed.getItems().addAll(dogAPI.getBreeds());
        dogBreed.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    String image = dogAPI.getImageUrl(newValue);
                    profilePicture.setImage(new Image(image));
                }
        );
    }

    @FXML
    public void saveButtonClick() {
        int animal_id = dataManager.getNextID();
        Animal dog = new Dog(name.getText(), Integer.parseInt(age.getText()), checkInDateTime.getValue(), Double.parseDouble(weight.getText()), childFriendly.getValue(), dogBreed.getValue(), animalType.getValue(), animal_id);
        model.getAnimals().add(dog);

        dataManager.saveAnimal(dog);

    }



    public void setModel(AnimalShelter model) {
        this.model = model;
    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}