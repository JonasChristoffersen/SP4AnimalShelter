package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import org.animalshelter.*;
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
        int family_id = dataManager.getMaxFosterFamilyID() + 1;
        FosterFamily fosterFamily = new FosterFamily(family_id, name.getText(), address.getText(), hasChildren.getValue(), false, null);
        //TODO: Fix rest of this save function
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }

    protected void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}
