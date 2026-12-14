package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.DataManager;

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
        if(type.getValue() != null && size.getValue() != null) {
            int cageId = dataManager.getMaxCageID() + 1;
            Cage c = new Cage(cageId, size.getValue(), type.getValue(), true, null);
            model.getCageHashMap().put(cageId, c);
            dataManager.saveCage(c);
        }
        System.out.println("hej");

    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}
