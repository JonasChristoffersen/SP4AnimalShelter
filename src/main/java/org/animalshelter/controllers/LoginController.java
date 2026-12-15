package org.animalshelter.controllers;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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

    @FXML
    public void onKeyPressed(KeyEvent keyEvent) {
        if (keyEvent.getCode().equals(KeyCode.ENTER)) {
            onLoginClick();
        }
    }
}