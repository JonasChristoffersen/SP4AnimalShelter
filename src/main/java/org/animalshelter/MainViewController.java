package org.animalshelter;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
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
        Parent animal = FXMLLoader.load(getClass().getResource("animal-list.fxml"));
        borderPane.setCenter(animal);

    }

    @FXML
    protected void onSeeProfile(ActionEvent event) {
        try {
            root = FXMLLoader.load(getClass().getResource("seeProfile.fxml"));
            stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch(Exception e) {
            System.out.println(e);
        }

    }

}
