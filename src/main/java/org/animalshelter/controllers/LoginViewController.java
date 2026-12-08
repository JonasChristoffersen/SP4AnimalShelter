package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginViewController {
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;

    private LoginFacade loginFacade;


    public LoginViewController setLoginFacade(LoginFacade loginFacade) {
        this.loginFacade = loginFacade;
        return this;
    }

    @FXML
    public void onLoginClick() {
        if (loginFacade.logInUser(textField.getText(), passwordField.getText())) {
            SceneController.changeSceneToMainView("/org/animalshelter/main-view.fxml", (Stage) textField.getScene().getWindow());
        } else{
            textField.setText("");
            passwordField.setText("");
        }
    }
}






