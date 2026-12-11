package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.text.Text;
import org.animalshelter.AnimalShelter;

public class MainDashboardController {
    private AnimalShelter model;

    @FXML
    private Text employees;
    @FXML
    private Text date;
    @FXML
    private Text cages;
    @FXML
    private Text animals;

    public void initialize(){
    }

    public void setDashboardValues() {
        employees.setText(String.valueOf(model.getEmployeeHashMap().size()));
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }


}
