package org.animalshelter;

import javafx.application.Application;
import javafx.stage.Stage;
import org.animalshelter.controllers.LoginFacade;
import org.animalshelter.controllers.SceneController;

public class Main extends Application {
    private static DBConnector dbConnector;
    private static DataParser dataParser;
    private static AnimalShelter animalShelter;
    private static LoginFacade loginFacade;

    public static void main(String[] args) {

/*        DogAPIClient api = new DogAPIClient();
        for (String breed : api.getBreeds()) {
            System.out.println(breed);
        }*/
        launch(args);
    }
    @Override
    public void start(Stage stage) {
        createObjects();
        SceneController.setStage(stage);
        SceneController.setAnimalShelter(animalShelter);
        SceneController.setLoginFacade(loginFacade);
        SceneController.showLoginScreen();
    }

    public void createObjects() {
        dbConnector = new DBConnector();
        dataParser = new DataParser(dbConnector);
        animalShelter = new AnimalShelter(dataParser);
        loginFacade = new LoginFacade(animalShelter, dataParser);
    }
}