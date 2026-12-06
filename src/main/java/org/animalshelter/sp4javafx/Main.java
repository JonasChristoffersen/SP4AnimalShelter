package org.animalshelter.sp4javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;



import java.io.IOException;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("animal-profile.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch(Exception e) {
            System.out.println(e);
        }
    }

/*    @Override
    public void start(Stage stage) throws IOException {
        try {
            Parent root = FXMLLoader.Load(this.getClass().getResource("animal-profile.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println(e);
        }
        //FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("animal-profile.fxml"));
        //Stage stage = new Stage();
        //Group root = new Group();
        //Scene animalProfile = new Scene(root, Color.BEIGE);

        //Image icon = new Image("src/main/java/animalShelter.png");
        //stage.getIcons().add(icon);

        //stage.setWidth(600);
        //stage.setHeight(400);

        //stage.setResizable(false);
        //stage.setTitle("AnimalProfile");
        //stage.setScene(scene);

        stage.show();
    }*/
}
