package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainViewController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    private BorderPane borderPane;
    @FXML
    private Label dashBoardText;

    @FXML
    public void seeAnimalList() throws IOException {
        Parent animal = FXMLLoader.load(getClass().getResource("/org/animalshelter/animal-list.fxml"));
        borderPane.setCenter(animal);

    }

    @FXML
    public void seeEmployeeList() throws IOException {
        Parent employee = FXMLLoader.load(getClass().getResource("/org/animalshelter/employee-list.fxml"));
        borderPane.setCenter(employee);

    }

    @FXML
    public void initialize() {
        dashBoardText.setText("Andreas sætter data ind her :)");

    }
}