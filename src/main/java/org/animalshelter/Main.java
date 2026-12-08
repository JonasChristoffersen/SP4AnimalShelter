package org.animalshelter;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.animalshelter.controllers.AnimalViewController;
import org.animalshelter.controllers.LoginViewController;
import org.animalshelter.controllers.MainViewController;
import org.animalshelter.controllers.SceneController;

public class Main extends Application {
    public static void main(String[] args) {

/*        DogAPIClient api = new DogAPIClient();
        for (String breed : api.getBreeds()) {
            System.out.println(breed);
        }*/
        launch(args);
    }
    @Override
    public void start(Stage stage) {
        SceneController.startProgram("/org/animalshelter/Login-view.fxml", stage);

        /*
        try {
            //Parent root = FXMLLoader.load(getClass().getResource("animal-profile.fxml"));
            Parent root = loader.load(getClass().getResource("Login-view.fxml"));
            LoginViewController loginViewController = loader.getController();
            loginViewController.setLoader(loader);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch(Exception e) {
            System.out.println(e);
        }
         */
    }
}