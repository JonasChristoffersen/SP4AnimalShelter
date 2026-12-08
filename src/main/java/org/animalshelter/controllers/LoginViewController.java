package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.animalshelter.facader.LoginFacade;

public class LoginViewController {
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;
    private LoginFacade loginFacade = new LoginFacade();

    @FXML
    public void onLoginClick() {
        if (loginFacade.logInUser(textField.getText(), passwordField.getText())) {
            System.out.println("It worked, we are logged into");
        } else{
            textField.setText("");
            passwordField.setText("");
        }
    }
}






