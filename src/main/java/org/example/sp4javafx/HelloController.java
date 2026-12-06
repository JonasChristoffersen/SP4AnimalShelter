package org.example.sp4javafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField textField;
    AuthenticateService authenticateService = new AuthenticateService();

    @FXML
    protected void onLoginClick() {
        User a = authenticateService.checkLogin(textField.getText(), passwordField.getText());
        if(a == null) {
            System.out.println("Det var ikke en rigtigt bruger");
        }
        else{
            System.out.println(a.getUserName() + " Has been login");
        }


    }



}
