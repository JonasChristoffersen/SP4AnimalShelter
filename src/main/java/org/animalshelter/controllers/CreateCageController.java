package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ChoiceBox;
import javafx.util.Duration;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.DataManager;
import org.controlsfx.control.Notifications;

public class CreateCageController {
    private AnimalShelter model;
    private DataManager dataManager;

    @FXML
    private ChoiceBox<String> size;

    @FXML
    private ChoiceBox<String> type;

    public void initialize() {
        size.getItems().addAll("Small", "Medium", "Large");
        type.getItems().addAll("Inside", "Outside");
    }

    protected void setModel(AnimalShelter animalShelter) {
        model = animalShelter;
    }

    public void saveCage() {
        try {
            int cageId = dataManager.getMaxCageID() + 1;
            Cage c = new Cage(cageId, size.getValue(), type.getValue(), true, null);
            model.getCageHashMap().put(cageId, c);
            dataManager.saveCage(c);

            Notifications.create()
                    .owner(size.getScene().getWindow())
                    .title("Saved")
                    .text("Cage has been saved.")
                    .position(Pos.BOTTOM_RIGHT)
                    .hideAfter(Duration.seconds(4))
                    .showInformation();

            ViewController.showMainDashboard();
        } catch (Exception e) {
            Notifications.create()
                    .owner(size.getScene().getWindow())
                    .title("Error")
                    .text("Please fill out all fields.")
                    .position(Pos.BOTTOM_RIGHT)
                    .hideAfter(Duration.seconds(4))
                    .showError();
        }
    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}
