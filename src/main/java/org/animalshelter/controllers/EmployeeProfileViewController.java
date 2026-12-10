package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.animalshelter.Employee;

public class EmployeeProfileViewController {

    public void setEmployee(Employee employee) {
        nameText.setText(employee.getName());
        addressText.setText(employee.getAddress());
        phoneNumberText.setText(String.valueOf(employee.getPhoneNumber()));
        genderText.setText(employee.getGender());
        birthdayText.setText(String.valueOf(employee.getBirthDay()));
        employmentText.setText(String.valueOf(employee.getFirstDay()));
        titleText.setText(employee.getTitle());
        employeeIDText.setText(String.valueOf(employee.getEmployeeID()));
        usernameText.setText(employee.getUsername());
        salaryText.setText(employee.getSalary() + " DKK");
    }

    @FXML
    private Label addressText;

    @FXML
    private Label phoneNumberText;

    @FXML
    private Label genderText;

    @FXML
    private Label birthdayText;

    @FXML
    private Label employmentText;

    @FXML
    private Label titleText;

    @FXML
    private Label employeeIDText;

    @FXML
    private Label usernameText;

    @FXML
    private Label nameText;

    @FXML
    private Label salaryText;

    @FXML
    private void seeEmployeeList() {
        SceneController.showEmployeeList();
    }
}
