package org.animalshelter.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.animalshelter.AnimalShelter;
import org.animalshelter.DBConnector;
import org.animalshelter.DataParser;

import java.io.IOException;

public class SceneController {

    private static FXMLLoader loader;
    private static Parent root;
    private static Scene scene;

    private static DBConnector dbConnector = new DBConnector();
    private static DataParser dataParser = new DataParser(dbConnector);
    private static AnimalShelter animalShelter = new AnimalShelter(dataParser);
    private static LoginFacade loginFacade = new LoginFacade(animalShelter, dataParser);

    private static void setRoot(String path) {
        try {
            loader = new FXMLLoader(SceneController.class.getResource(path));
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void setScene(Parent root, Stage stage) {
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void startProgram(String path, Stage stage) {
        setRoot(path);
        LoginViewController controller = loader.getController();
        controller.setLoginFacade(loginFacade);
        setScene(root, stage);
    }

    protected static void changeSceneToMainView(String path, Stage stage) {
        setRoot(path);
        MainViewController controller = loader.getController();
        controller.setModel(animalShelter);
        setScene(root, stage);
    }

    protected static void changeCenterPanel(String path) {
        MainViewController controller = loader.getController();
        controller.setBorderPane(path);
    }
}