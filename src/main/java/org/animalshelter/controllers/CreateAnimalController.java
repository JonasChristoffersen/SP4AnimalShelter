package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.animalshelter.*;
import org.controlsfx.control.Notifications;
import org.controlsfx.control.SearchableComboBox;

import javax.swing.text.View;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CreateAnimalController {

    private AnimalShelter model;
    private DataManager dataManager;
    private Cage cageSelected;

    @FXML
    private ChoiceBox<String> animalType;
    @FXML
    private SearchableComboBox<String> dogBreed;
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
    private Label descriptionText;
    @FXML
    ChoiceBox<Cage> cageChoiceBox;

    @FXML
    public void initialize() {
        animalType.getItems().addAll("Dog");

        childFriendly.getItems().addAll(true,false);

        checkInDateTime.setOnAction(e  -> {
            LocalDate date = checkInDateTime.getValue();
            System.err.println("Selected date: " + date);
        });

        animalType.setOnAction(this::getBreeds);
        dogBreed.setOnAction(this::setCages);
    }

    private void setCages(ActionEvent event) {
        for (Cage c : model.getCageHashMap().values()) {
            if(c.getIsAvailable()) {
                cageChoiceBox.getItems().add(c);
            }
            cageChoiceBox.getSelectionModel().selectedItemProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        cageSelected = newValue;
                    });
        }
    }

    private void getBreeds(ActionEvent event){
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
    }

    @FXML
    protected void saveButtonClick() {
        try {
            int animal_id = dataManager.getMaxAnimalID() + 1;
            Animal dog = new Dog(name.getText(), Integer.parseInt(age.getText()), checkInDateTime.getValue(), Double.parseDouble(weight.getText()), childFriendly.getValue(), dogBreed.getValue(), animalType.getValue(), animal_id, model.getBreedMap().get(dogBreed.getValue()).getImagePath(), model.getBreedMap().get(dogBreed.getValue()).getDescription());
            model.addToAnimalList(dog);
            dataManager.saveAnimal(dog);
            cageSelected.setOccupiedBy(dog);
            dataManager.updateCage(cageSelected);

            Notifications.create()
                    .owner(name.getScene().getWindow())
                    .title("Saved")
                    .text(name.getText() + " has been saved.")
                    .position(Pos.BOTTOM_RIGHT)
                    .hideAfter(Duration.seconds(4))
                    .showInformation();

            ViewController.showMainDashboard();
        } catch (Exception e) {
            Notifications.create()
                    .owner(name.getScene().getWindow())
                    .title("Error")
                    .text("Please fill out all fields.")
                    .position(Pos.BOTTOM_RIGHT)
                    .hideAfter(Duration.seconds(4))
                    .showError();
        }
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }

    protected void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}