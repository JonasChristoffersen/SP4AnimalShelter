package org.animalshelter.controllers;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Session;
import org.controlsfx.control.SearchableComboBox;

import java.util.ArrayList;

public class MenuController {
    private Session session;
    private ObservableList<Animal> animals;

    @FXML
    private BorderPane borderPane;
    @FXML
    private Label userID;
    @FXML
    private Button employeeListButton;
    @FXML
    private SearchableComboBox<Animal> searchBar;

    @FXML
    public void initialize() {
        ViewController.setBorderPane(borderPane);
    }


    protected void adminRights() {
        if(!session.getCurrentEmployee().getIsAdmin()) {
            employeeListButton.setVisible(false);
        }
    }

    @FXML
    public void seeEmployeeProfile() {
        ViewController.showEmployeeProfile(session.getCurrentEmployee());
    }

    @FXML
    public void seeMainDashboard(){
        ViewController.showMainDashboard();
    }

    @FXML
    private void seeAnimalList() {
        ViewController.showAnimalList();
    }

    @FXML
    private void seeEmployeeList() {
        ViewController.showEmployeeList();
    }

    @FXML
    private void showCageList() {
        ViewController.showCageList();
    }

    @FXML
    public void showCreateCage() {
        ViewController.showCreateCage();
    }

    @FXML
    private void seeCreateAnimal() {
        ViewController.showCreateAnimal();
    }

    @FXML
    protected void seeFosterFamilyList() {
        ViewController.showFosterFamilyList();
    }

    @FXML
    private void handleLogout() {
        session.setCurrentUser(null);
        ViewController.showLoginScreen();
    }
    @FXML
    public void showCreateJournalEntry() {
        ViewController.showCreateJournalEntry();
    }

    @FXML
    private void seeCreateFosterFamily() {
        ViewController.showCreateFosterFamily();
    }

    private void showMainDashboard(){
        ViewController.showMainDashboard();
    }

    protected void setSession(Session session) {
        this.session = session;
    }

    protected void setUserID() {
        userID.setText(String.valueOf(session.getCurrentEmployee().getEmployeeID()));
    }

    protected void setAnimals(ObservableList<Animal> animals) {
        this.animals = animals;
    }

    @FXML
    protected void addAnimalsToSearchBar() {
        this.searchBar.setItems(this.animals);
    }

    @FXML
    protected void seeAnimalProfile() {
        Animal animal = searchBar.getValue();
        if (animal != null) {
            searchBar.setValue(null);
            ViewController.showAnimalProfile(animal);
        }
    }

}