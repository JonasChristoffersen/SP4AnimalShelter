package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.animalshelter.LoginFacade;

public class LoginController {
    private LoginFacade loginFacade;

    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;

    protected void setLoginFacade(LoginFacade loginFacade) {
        this.loginFacade = loginFacade;
    }

    @FXML
    private void onLoginClick() {
        if (loginFacade.authenticateLogin(textField.getText(), passwordField.getText())) {
            ViewController.showMenuView();
            ViewController.showMainDashboard();
        } else{
            textField.setText("");
            passwordField.setText("");
        }
    }
}