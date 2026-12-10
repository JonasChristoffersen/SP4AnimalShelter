package org.animalshelter;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    private SystemApplication systemApplication;


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        systemApplication = new SystemApplication();
        systemApplication.start(stage);


    }


}