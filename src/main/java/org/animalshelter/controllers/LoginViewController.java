package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.animalshelter.facader.LoginFacade;

public class LoginViewController {
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;
    private FXMLLoader loader;

    private LoginFacade loginFacade = null;


    public void setLoginFacade(LoginFacade loginFacade) {
        this.loginFacade = loginFacade;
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

    public void setLoader(FXMLLoader loader) {
        this.loader = loader;
    }
}






