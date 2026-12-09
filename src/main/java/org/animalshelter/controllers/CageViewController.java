package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

        assignAnimalColumn.setCellFactory(column -> new TableCell<Cage, Void>() {
            private final Button button = new Button("Assign animal"); {
                button.setOnAction(event -> {
                    Cage cage = getTableView().getItems().get(getIndex());
                    System.out.println("Clicked cageID:  " + cage.getCageID());
                    //Add a method here to perform assign of cage!
                    cage.toggleAvailable();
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
        assignAnimalColumn.setSortable(false);
        occupiedByColumn.setSortable(false);
    }

    public void loadData() {
        cageTable.setItems(model.getCages());
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }
}
