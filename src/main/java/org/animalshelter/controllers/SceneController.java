package org.animalshelter.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.DataManager;
import org.animalshelter.Employee;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;

public class SceneController {

    private static BorderPane borderPane;
    private static Stage stage;
    private static AnimalShelter animalShelter;
    private static LoginFacade loginFacade;
    private static Session session;
    private static DataManager dataManager;


    public static FXMLLoader loadView(String path) {
        URL location = SceneController.class.getResource(path);
        if (location == null) {
            throw new IllegalArgumentException("FXML file not found: " + path);
        }

        try {
            FXMLLoader loader = new FXMLLoader(location);
            loader.load();
            return loader;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new UncheckedIOException("Failed to load " + path, e);
        }
    }

    public static void showLoginScreen() {
        FXMLLoader loader = loadView("/org/animalshelter/Login-view.fxml");
        LoginViewController controller = loader.getController();
        controller.setLoginFacade(loginFacade);
        Scene scene = new Scene(loader.getRoot());
        stage.setScene(scene);
        stage.show();
    }

    public static void showMainView() {
        FXMLLoader loader = loadView("/org/animalshelter/main-view.fxml");
        MainViewController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setSession(session);
        controller.setUserID();
        Scene scene = new Scene(loader.getRoot());
        stage.setScene(scene);
        stage.show();
    }

    public static void showMainDashboard(){
        FXMLLoader loader = loadView("/org/animalshelter/main-dashboard.fxml");
        MainDashboardController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDashboardValues();
        borderPane.setCenter(loader.getRoot());
    }

    public static void showAnimalList() {
        FXMLLoader loader = loadView("/org/animalshelter/animal-list.fxml");
        AnimalViewController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
    }

    public static void showCageList() {
        FXMLLoader loader = loadView("/org/animalshelter/cage-list.fxml");
        CageViewController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
    }

    public static void showEmployeeProfile(Employee employee) {
        FXMLLoader loader = loadView("/org/animalshelter/employee-profile.fxml");
        EmployeeProfileViewController controller = loader.getController();
        controller.setEmployee(employee);
        borderPane.setCenter(loader.getRoot());
    }

    public static void showAnimalProfile(Animal animal) {
        FXMLLoader loader = loadView("/org/animalshelter/animal-profile.fxml");
        AnimalProfileViewController controller = loader.getController();
        controller.setAnimal(animal);
        borderPane.setCenter(loader.getRoot());


    }

    public static void showCreateAnimal() {
        FXMLLoader loader = loadView("/org/animalshelter/create-animal-view.fxml");
        CreateAnimalViewController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        borderPane.setCenter(loader.getRoot());
    }

    public static void showEmployeeList() {
        FXMLLoader loader = loadView("/org/animalshelter/employee-list.fxml");
        EmployeeListViewController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
    }

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void setBorderPane(BorderPane b) {
        borderPane = b;
    }

    public static void setAnimalShelter(AnimalShelter a) {
        animalShelter = a;
    }

    public static void setLoginFacade(LoginFacade l) {
        loginFacade = l;
    }

    public static void setSession(Session s) {
        session = s;

    }

    public static void setDataManager(DataManager dataManager) {
        SceneController.dataManager = dataManager;
    }
}