package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
    public void seeAnimalList(ActionEvent event) throws IOException {
        Parent animal = FXMLLoader.load(getClass().getResource("/org/animalshelter/animal-list.fxml"));
        borderPane.setCenter(animal);

    }
}