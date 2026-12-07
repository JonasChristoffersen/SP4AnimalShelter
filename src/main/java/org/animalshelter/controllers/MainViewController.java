package org.animalshelter.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainViewController {

    @FXML
    public void seeAnimalList() {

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
