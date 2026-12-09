package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import org.animalshelter.AnimalShelter;

public class MainViewController {
    @FXML
    private BorderPane borderPane;

    @FXML
    private Label userID;
    private AnimalShelter model;

    @FXML
    public void seeAnimalList() {
        SceneController.showAnimalList();
    }

    @FXML
    public void seeEmployeeProfile() {
        SceneController.showEmployeeProfile();
    }

    @FXML
    public void showCageList() {
        SceneController.showCageList();
    }

    /*
    @FXML
    public void seeCreateAnimal() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/create-animal-view.fxml"));
        Parent createAnimalView = loader.load();
        borderPane.setCenter(createAnimalView);
    }

/*
    @FXML
    public void seeEmployeeList() throws IOException {
        Parent employee = FXMLLoader.load(getClass().getResource("/org/animalshelter/employee-list.fxml"));
        borderPane.setCenter(employee);

    }
 */

    @FXML
    public void initialize() {
        SceneController.setBorderPane(borderPane);
        userID.setText(String.valueOf(Session.getCurrentEmployee().getEmployeeID()));
    }

    public void setModel(AnimalShelter animalShelter) {
        this.model = animalShelter;
    }

}