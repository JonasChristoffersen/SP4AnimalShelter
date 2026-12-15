package org.animalshelter.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.DataManager;

public class CageListController {
    private AnimalShelter model;
    private DataManager dataManager;

    @FXML
    private TableView<Cage> cageTable;
    @FXML
    private TableColumn<Cage, Integer> idColumn;
    @FXML
    private TableColumn<Cage, String> typeColumn;
    @FXML
    private TableColumn<Cage, String> sizeColumn;
    @FXML
    private TableColumn<Cage, Boolean> isAvailableColumn;
    @FXML
    private TableColumn<Cage, Void> assignAnimalColumn;
    @FXML
    private TableColumn<Cage, Animal> occupiedByColumn;
    @FXML
    private TableColumn<Cage, Void> emptyCageColumn;
    @FXML
    private TableColumn<Cage, Void> deleteCageColumn;

    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("cageID"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("cageType"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("cageSize"));
        isAvailableColumn.setCellValueFactory(new PropertyValueFactory<>("isAvailable"));
        occupiedByColumn.setCellValueFactory(new PropertyValueFactory<>("occupiedBy"));

        assignAnimalColumn.setCellFactory(column -> new TableCell<Cage, Void>() {
            private final ChoiceBox<Animal> dropDownAnimal = new ChoiceBox<>();

            {
                dropDownAnimal.setMinWidth(100);
                assignAnimalColumn.setText("Assign animal");
                dropDownAnimal.setItems(model.getUncagedAnimals());
                dropDownAnimal.getSelectionModel().selectedItemProperty().addListener(
                        (observable, oldValue, newValue) -> {
                            Cage cage = getTableView().getItems().get(getIndex());
                            if (cage.getOccupiedBy() != null) {
                                model.getUncagedAnimals().add(cage.getOccupiedBy());
                            }
                            cage.setOccupiedBy(newValue);
                            dataManager.updateCage(cage);
                            model.getUncagedAnimals().remove(newValue);
                            getTableView().refresh();
                        }
                );
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(dropDownAnimal);
                }
            }
        });
        assignAnimalColumn.setSortable(false);
        occupiedByColumn.setSortable(false);

        emptyCageColumn.setCellFactory(column -> new TableCell<Cage, Void>() {
            private final Button button = new Button("Remove");

            {
                button.setOnAction(event -> {
                    Cage cage = getTableView().getItems().get(getIndex());
                    model.getUncagedAnimals().add(cage.getOccupiedBy());
                    cage.setOccupiedBy(null);
                    dataManager.updateCage(cage);
                    getTableView().refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(button);
                }
            }
        });
        emptyCageColumn.setSortable(false);

        deleteCageColumn.setCellFactory(column -> new TableCell<>() {
            private final Button button = new Button("Delete cage");
            {
                button.setOnAction(event -> {
                    Cage cage = getTableView().getItems().get(getIndex());
                    cage.setOccupiedBy(null);
                    dataManager.updateCage(cage);
                    dataManager.deleteCage(cage);
                    model.getCageHashMap().remove(cage.getCageID());
                    ViewController.showCageList(); //Ikke gik Mathias, det her er ikke den rigtigte løsning :) BH:Andreas
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(button);
                }
            }
        });


    }

    protected void loadData() {
        ObservableList<Cage> cageList = FXCollections.observableArrayList(model.getCageHashMap().values());
        cageTable.setItems(cageList);
        cageTable.getSortOrder().add(idColumn);
        cageTable.sort();
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }

    protected void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}