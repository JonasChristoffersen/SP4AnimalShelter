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
    private AnimalShelter model;

    private FXMLLoader loader;

    @FXML
    public void seeAnimalList() throws IOException  {
        /*
        Parent animalRoot = loader.load();
        AnimalViewController controller = loader.getController();
        controller.setModel(model);
        controller.loadData();
        borderPane.setCenter(animalRoot);

         */
        SceneController.changeCenterPanel("/org/animalshelter/animal-list.fxml");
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

    public void setBorderPane(String path) {
        try {
            Parent scene = loader.load(getClass().getResource(path));
            this.borderPane.setCenter(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /*
    @FXML
    public void seeEmployeeList() throws IOException {
        Parent employee = FXMLLoader.load(getClass().getResource("/org/animalshelter/employee-list.fxml"));
        borderPane.setCenter(employee);

    }

 */

    public void setLoader(FXMLLoader loader) {
        this.loader = loader;
    }

    @FXML
    public void initialize() {
        userID.setText(String.valueOf(Session.getCurrentEmployee().getEmployeeID()));
    }

    public void setModel(AnimalShelter animalShelter) {
        this.model = animalShelter;
    }

}