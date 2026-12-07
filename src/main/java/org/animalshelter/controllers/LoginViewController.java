package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.animalshelter.facader.LoginFacade;

public class LoginViewController {
    public class HelloController {
        @FXML
        private PasswordField passwordField;
        @FXML
        private TextField textField;
        private LoginFacade loginFacade = new LoginFacade();

        @FXML
        protected void onLoginClick() {
            if (loginFacade.logInUser(textField.getText(), passwordField.getText())) {
                System.out.println("Det her er login");
            } else {
                System.out.println("Det fejlede");
            }


        }
    }
}






