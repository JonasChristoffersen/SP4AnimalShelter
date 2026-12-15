package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.util.Duration;
import org.animalshelter.*;
import org.controlsfx.control.Notifications;

import java.time.LocalDate;

public class CreateFosterFamilyController {
    private AnimalShelter model;
    private DataManager dataManager;

    @FXML
    private TextField name;
    @FXML
    private TextField address;
    @FXML
    private ChoiceBox<Boolean> hasChildren;

    @FXML
    public void initialize() {
        hasChildren.getItems().addAll(true,false);
    }

    @FXML
    public void saveButtonClick() {
        try {
            int family_id = dataManager.getMaxFosterFamilyID() + 1;
            FosterFamily fosterFamily = new FosterFamily(family_id, name.getText(), address.getText(), hasChildren.getValue(), false, null);
            model.addFosterFamilyToList(family_id, fosterFamily);
            dataManager.saveFosterFamily(fosterFamily);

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
