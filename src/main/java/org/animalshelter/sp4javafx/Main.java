package org.animalshelter.sp4javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.sp4javafx.HelloApplication;

import java.io.IOException;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("animal-profile.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Group root = new Group();
        Scene animalProfile = new Scene(root, Color.BEIGE);

        //Image icon = new Image("src/main/java/animalShelter.png");
        //stage.getIcons().add(icon);

        stage.setWidth(1000);
        stage.setHeight(600);

        stage.setResizable(false);
        stage.setTitle("AnimalProfile");
        stage.setScene(scene);

        stage.show();
    }
}
