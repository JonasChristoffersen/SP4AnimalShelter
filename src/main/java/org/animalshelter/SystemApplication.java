package org.animalshelter;

import javafx.stage.Stage;
import org.animalshelter.controllers.LoginFacade;
import org.animalshelter.controllers.SceneController;
import org.animalshelter.controllers.Session;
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
        createObjects();
        initializeSceneController(stage);
        SceneController.showLoginScreen();
    }

    public void initializeSceneController(Stage stage) {
        SceneController.setStage(stage);
        SceneController.setAnimalShelter(animalShelter);
        SceneController.setLoginFacade(loginFacade);
        SceneController.setSession(session);
        SceneController.setDataManager(dataManager);
    }

    public void createObjects() {
        dbConnector = new DBConnector();
        dataParser = new DataParser();
        session = new Session();
        dogApi = new DogAPIClient();
        dataManager = new DataManager(dbConnector,dataParser);
        encoder = new BCryptPasswordEncoder(5);
        ArrayList<Animal> animals = dataManager.loadAnimal();
        HashMap<Integer, Cage> cageHashMap = dataManager.loadCages(animals);
        animalShelter = new AnimalShelter(dataManager.loadEmployees(), animals, cageHashMap, dogApi.getBreeds());
        loginFacade = new LoginFacade(animalShelter, encoder,session);
    }








}
