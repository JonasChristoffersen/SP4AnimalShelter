package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.animalshelter.AnimalShelter;
import org.animalshelter.DataParser;
import org.animalshelter.Employee;

import java.io.IOException;

public class MainViewController {
    @FXML
    private BorderPane borderPane;

    @FXML
    private Label userID;


    @FXML
    public void seeAnimalList() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/animal-list.fxml"));
        Parent animalRoot = loader.load();
        AnimalViewController controller = loader.getController();
        controller.setModel(new AnimalShelter());
        controller.loadData();
        borderPane.setCenter(animalRoot);
    }

    @FXML
    public void seeEmployeeProfile() throws IOException {
        Employee currentEmployee = Session.getCurrentEmployee();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/employee-profile.fxml"));
        Parent employeeView = loader.load();

        EmployeeViewController controller = loader.getController();
        controller.setEmployee(currentEmployee);

        borderPane.setCenter(employeeView);
    }

    @FXML
    public void seeCreateAnimal() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/create-animal-view.fxml"));
        Parent createAnimalView = loader.load();
        borderPane.setCenter(createAnimalView);
    }

/*
    @FXML
    public void seeEmployeeList() throws IOException {
        Parent employee = FXMLLoader.load(getClass().getResource("/org/animalshelter/employee-list.fxml"));
        borderPane.setCenter(employee);

    }

 */

    @FXML
    public void initialize() {
        userID.setText(String.valueOf(Session.getCurrentEmployee().getEmployeeID()));
    }
}