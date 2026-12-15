package org.animalshelter.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.animalshelter.*;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;

public class ViewController {

    private static BorderPane borderPane;
    private static Stage stage;
    private static AnimalShelter animalShelter;
    private static LoginFacade loginFacade;
    private static Session session;
    private static DataManager dataManager;
    private static Runnable task;


    private static FXMLLoader loadView(String path) {
        URL location = ViewController.class.getResource(path);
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
        LoginController controller = loader.getController();
        controller.setLoginFacade(loginFacade);
        Scene scene = new Scene(loader.getRoot());
        stage.setScene(scene);
        stage.show();
        task = ViewController::showLoginScreen;
    }

    protected static void showMenuView() {
        FXMLLoader loader = loadView("/org/animalshelter/menu-view.fxml");
        MenuController controller = loader.getController();
        controller.setSession(session);
        controller.setUserID();
        controller.adminRights();
        controller.setAnimals(animalShelter.getAnimals());
        Scene scene = new Scene(loader.getRoot());
        stage.setScene(scene);
        stage.show();
        task = ViewController::showMenuView;
    }

    protected static void showMainDashboard(){
        FXMLLoader loader = loadView("/org/animalshelter/main-dashboard.fxml");
        MainDashboardController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDashboardValues();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showMainDashboard;
    }

    protected static void showAnimalList() {
        FXMLLoader loader = loadView("/org/animalshelter/animal-list.fxml");
        AnimalListController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.loadData();
        controller.setDataManager(dataManager);
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showAnimalList;
    }

    protected static void showCageList() {
        FXMLLoader loader = loadView("/org/animalshelter/cage-list.fxml");
        CageListController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCageList;
    }

    protected static void showCreateCage() {
        FXMLLoader loader = loadView("/org/animalshelter/create-cage-view.fxml");
        CreateCageController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateCage;

    }

    protected static void showEmployeeList() {
        FXMLLoader loader = loadView("/org/animalshelter/employee-list.fxml");
        EmployeeListController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showEmployeeList;
    }

    protected static void showEmployeeProfile(Employee employee) {
        FXMLLoader loader = loadView("/org/animalshelter/employee-profile.fxml");
        EmployeeProfileController controller = loader.getController();
        controller.setEmployee(employee);
        borderPane.setCenter(loader.getRoot());
    }

    protected static void showAnimalProfile(Animal animal) {
        FXMLLoader loader = loadView("/org/animalshelter/animal-profile.fxml");
        AnimalProfileController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setAnimal(animal);
        controller.addJournalEntries(animal);
        borderPane.setCenter(loader.getRoot());
    }

    protected static void showCreateAnimal() {
        FXMLLoader loader = loadView("/org/animalshelter/create-animal-view.fxml");
        CreateAnimalController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        controller.setCages();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateAnimal;
    }

    public static void showCreateFosterFamily() {
        FXMLLoader loader = loadView("/org/animalshelter/create-foster-family.fxml");
        CreateFosterFamilyController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setDataManager(dataManager);
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateAnimal;
    }

    protected static void showFosterFamilyList() {
        FXMLLoader loader = loadView("/org/animalshelter/foster-family-list.fxml");
        FosterFamilyListController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.loadData();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateAnimal;
    }

    protected static void showFosterFamilyProfile(FosterFamily fosterFamily) {
        FXMLLoader loader = loadView("/org/animalshelter/foster-family-profile.fxml");
        FosterFamilyProfileController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setFosterFamily(fosterFamily);
        controller.setUpForAdoptionAnimals();
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateAnimal;

    }

    protected static void showCreateJournalEntry() {
        FXMLLoader loader = loadView("/org/animalshelter/create-journal-entry.fxml");
        CreateJournalEntryController controller = loader.getController();
        controller.setModel(animalShelter);
        controller.setAnimals();
        controller.setTypes();
        controller.setSession(session);
        borderPane.setCenter(loader.getRoot());
        task = ViewController::showCreateJournalEntry;
    }

    protected static void goBack() {
        task.run();
    }
    public static void setStage(Stage stage) {
        ViewController.stage = stage;
    }



    protected static void setBorderPane(BorderPane borderPane) {
        ViewController.borderPane = borderPane;
    }

    public static void setAnimalShelter(AnimalShelter animalShelter) {
        ViewController.animalShelter = animalShelter;
    }

    public static void setLoginFacade(LoginFacade loginFacade) {
        ViewController.loginFacade = loginFacade;
    }

    public static void setSession(Session session) {
        ViewController.session = session;

    }

    public static void setDataManager(DataManager dataManager) {
        ViewController.dataManager = dataManager;
    }

}