package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import org.animalshelter.Employee;
import org.animalshelter.Session;

import java.io.IOException;

public class MainViewController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    private BorderPane borderPane;

    @FXML
    private Label dashBoardText;

    @FXML
    public void seeAnimalList() throws IOException {
        Parent animal = FXMLLoader.load(getClass().getResource("/org/animalshelter/animal-list.fxml"));
        borderPane.setCenter(animal);
    }

/*    @FXML
    public void seeEmployeeProfile() throws IOException {
        Parent employee = FXMLLoader.load(getClass().getResource("/org/animalshelter/employee-profile.fxml"));
        Employee currentEmployee = Session.getCurrentEmployee();

        Parent employeeView = employee.load();

        EmployeeViewController controller = employee.getController();
        controller.setEmployee(currentEmployee);

        borderPane.setCenter(employee);
    }*/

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
    public void initialize() {
        dashBoardText.setText("Andreas sætter data ind her :)");
    }

    //addressText
    //phoneNumberText
    //genderText
    //birthdayText
    //employmentText
    //titleText
    //employeeIDText
    //usernameText
    //nameText

}