package org.animalshelter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.animalshelter.controllers.AnimalViewController;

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
        AnimalShelter animalShelter = new AnimalShelter();
        new AnimalViewController(animalShelter);

        try {
            //Parent root = FXMLLoader.load(getClass().getResource("animal-profile.fxml"));
            Parent root = FXMLLoader.load(getClass().getResource("main-view.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}