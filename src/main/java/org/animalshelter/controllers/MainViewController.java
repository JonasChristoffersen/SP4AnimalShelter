package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.animalshelter.AnimalShelter;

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
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/animal-list.fxml"));
        Parent animalRoot = loader.load();
        AnimalViewController controller = loader.getController();
        controller.setModel(new AnimalShelter());
        controller.loadData();
        borderPane.setCenter(animalRoot);

    }

    @FXML
    public void initialize() {
        dashBoardText.setText("Andreas sætter data ind her :)");

    }
}