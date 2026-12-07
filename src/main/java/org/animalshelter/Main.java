package org.animalshelter;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        DogAPIClient api = new DogAPIClient();
        for (String breed : api.getBreeds()) {
            System.out.println(breed);
        }
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

    }
}
