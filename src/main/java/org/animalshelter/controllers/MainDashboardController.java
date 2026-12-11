package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.text.Text;
import org.animalshelter.AnimalShelter;


public class MainDashboardController {
    AnimalShelter model;

    @FXML
    private Text employees;
    @FXML
    private Text date;
    @FXML
    private Text cages;
    @FXML
    private Text animals;

    public void initialize(){
        EmployeeListViewController employee = new EmployeeListViewController();
        employee.loadData();
        employees.setText(String.valueOf(employee.getEmployeeCount()));

    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }


}
