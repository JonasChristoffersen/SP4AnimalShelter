package org.animalshelter;

import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.animalshelter.controllers.ViewController;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.HashMap;

public class SystemApplication {
    private DBConnector dbConnector;
    private DataParser dataParser;
    private DataManager dataManager;
    private AnimalShelter animalShelter;
    private LoginFacade loginFacade;
    private BCryptPasswordEncoder encoder;
    private Session session;
    private DogAPIClient dogApi;

    public void start(Stage stage) {
        stage.getIcons().add(new Image(getClass().getResourceAsStream("Poteposten_logo.png")));
        createObjects();
        setMinSize(stage);
        initializeSceneController(stage);
        ViewController.showLoginScreen();
    }

    private void initializeSceneController(Stage stage) {
        ViewController.setStage(stage);
        ViewController.setAnimalShelter(animalShelter);
        ViewController.setLoginFacade(loginFacade);
        ViewController.setSession(session);
        ViewController.setDataManager(dataManager);
    }

    private void createObjects() {
        dbConnector = new DBConnector();
        dataParser = new DataParser();
        session = new Session();
        dogApi = new DogAPIClient();
        dataManager = new DataManager(dbConnector,dataParser);
        encoder = new BCryptPasswordEncoder(5);
        ArrayList<Animal> animals = dataManager.loadAnimalList();
        HashMap<Integer, Cage> cageHashMap = dataManager.loadCageMap(animals);
        HashMap<Integer, FosterFamily> fosterFamilyMap = dataManager.loadFosterFamilyMap(animals);
        animalShelter = new AnimalShelter(dataManager.loadEmployeeMap(), animals, cageHashMap, dogApi.getBreedMap(), fosterFamilyMap);
        loginFacade = new LoginFacade(animalShelter, encoder,session);
    }

    private void setMinSize(Stage stage) {
        stage.setMinHeight(600);
        stage.setMinWidth(1000);
    }
}