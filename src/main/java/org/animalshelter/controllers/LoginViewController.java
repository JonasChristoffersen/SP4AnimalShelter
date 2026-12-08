package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.LoadException;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.animalshelter.facader.LoginFacade;

import java.io.IOException;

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
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/animalshelter/main-view.fxml"));
                    Parent root = loader.load();
                    Stage stage = (Stage) textField.getScene().getWindow();
                    Scene scene = new Scene(root);
                    stage.setScene(scene);
                    stage.show();
                } catch(LoadException e) {
                    e.printStackTrace();
                } catch(IOException e) {
                    e.printStackTrace();
                }
            System.out.println("It worked, we are logged into");
        } else{
            textField.setText("");
            passwordField.setText("");
        }
    }
}






