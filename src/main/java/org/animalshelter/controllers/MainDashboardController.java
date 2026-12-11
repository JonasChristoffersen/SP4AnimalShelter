package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.text.Text;
import org.animalshelter.AnimalShelter;

    
in-dashboard-2
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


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
        cages.setText(String.valueOf(model.getCageHashMap().size()));
        animals.setText(String.valueOf(model.getAnimals().size()));
        date.setText(String.valueOf(getLocalDate()));

    }

    private String getLocalDate(){
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String localDateFormat = dateTimeFormatter.format(localDate);
        return localDateFormat;
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }


}
