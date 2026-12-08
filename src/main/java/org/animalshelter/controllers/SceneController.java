package org.animalshelter.controllers;

import javafx.fxml.FXMLLoader;
import javafx.fxml.LoadException;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.animalshelter.AnimalShelter;
import org.animalshelter.DBConnector;
import org.animalshelter.DataParser;
import org.animalshelter.facader.LoginFacade;

import java.io.IOException;
import java.util.Objects;


public class SceneController {

    private static FXMLLoader loader = new FXMLLoader();
    private static DBConnector dbConnector = new DBConnector();
    private static DataParser dataParser = new DataParser(dbConnector);
    private static AnimalShelter animalShelter = new AnimalShelter(dataParser);
    private static Parent root = null;
    private static Scene scene = null;

    private static void setRoot(String path) {
        try {
            root = loader.load(SceneController.class.getResource(path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void setScene(Parent root, Stage stage) {
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    protected static void changeSceneToMainView(String path, Stage stage) {
        setRoot(path);
        MainViewController mainViewController = loader.getController();
        mainViewController.setModel(animalShelter);
        setScene(root, stage);
    }

    protected static void changeCenterPanel(String path) {
        MainViewController controller = loader.getController();
        controller.setBorderPane(path);
    }

    protected static void changeLoginView(String path, Stage stage) {
        setRoot(path);
        LoginViewController loginViewController = new LoginViewController();
        loader.setController(loginViewController);
        loginViewController.setLoginFacade(new LoginFacade(animalShelter, dataParser));
        setScene(root, stage);
    }

    public static void startProgram(String path, Stage stage) {
        setRoot(path);
        LoginViewController loginViewController = new LoginViewController();
        loader.setController(loginViewController);
        loginViewController.setLoginFacade(new LoginFacade(animalShelter, dataParser));

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}