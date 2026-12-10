package org.animalshelter.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;

public class CageViewController {
    AnimalShelter model;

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

    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("cageID"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("cageType"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("cageSize"));
        isAvailableColumn.setCellValueFactory(new PropertyValueFactory<>("available"));
        occupiedByColumn.setCellValueFactory(new PropertyValueFactory<>("occupiedBy"));

/*        occupiedByColumn.setCellFactory(column -> new TableCell<Cage, Animal>() {
            @Override
            protected void updateItem(Animal animal, boolean empty) {
                super.updateItem(animal, empty);

                if (empty) {
                    setText(null);
                } else if (animal == null) {
                    setText("No animal assigned");
                } else {
                    setText(animal.getName());
                }
            }
        });*/

        assignAnimalColumn.setCellFactory(column -> new TableCell<Cage, Void>() {
            private final ChoiceBox<Animal> dropDownAnimal = new ChoiceBox<>(); {
                dropDownAnimal.setMinWidth(125);
                assignAnimalColumn.setText("Assign animal");
                dropDownAnimal.setItems(model.getAnimals());
                dropDownAnimal.getSelectionModel().selectedItemProperty().addListener(
                        (observable, oldValue, newValue) -> {
                            Cage cage = getTableView().getItems().get(getIndex());
                            cage.toggleAvailable();
                            cage.setOccupiedBy(newValue);
                            //setOccupiedByText(cage, newValue);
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
    }

    public void setOccupiedByText(Cage cage, Animal animal) {
        System.out.println(occupiedByColumn.getCellValueFactory());
    }

    public void loadData() {
        ObservableList<Cage> cageList = FXCollections.observableArrayList(model.getCageHashMap().values());
        cageTable.setItems(cageList);
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }
}
