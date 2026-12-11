package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.animalshelter.LoginFacade;

public class LoginController {
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;

    private LoginFacade loginFacade;

    public void setLoginFacade(LoginFacade loginFacade) {
        this.loginFacade = loginFacade;
    }

    @FXML
    public void onLoginClick() {
        if (loginFacade.logInUser(textField.getText(), passwordField.getText())) {
            SceneController.showMainView();
            SceneController.showMainDashboard();
        } else{
            textField.setText("");
            passwordField.setText("");
        }
    }
}






