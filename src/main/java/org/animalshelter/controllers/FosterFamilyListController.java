package org.animalshelter.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.FosterFamily;

public class FosterFamilyListController {
    private AnimalShelter model;

    @FXML
    private TableView<FosterFamily> fosterFamilyTable;
    @FXML
    private TableColumn<FosterFamily, Integer> familyIDColumn;
    @FXML
    private TableColumn<FosterFamily, String> nameColumn;
    @FXML
    private TableColumn<FosterFamily, String> addressColumn;
    @FXML
    private TableColumn<FosterFamily, Boolean> hasChildrenColumn;
    @FXML
    private TableColumn<FosterFamily, Boolean> hasAnimalColumn;
    @FXML
    private TableColumn<FosterFamily, Animal> animalIDColumn;
    @FXML
    private TableColumn<FosterFamily, Void> profileButtonColumn;

    public void initialize() {
        familyIDColumn.setCellValueFactory(new PropertyValueFactory<>("familyID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        hasChildrenColumn.setCellValueFactory(new PropertyValueFactory<>("hasChildren"));
        hasAnimalColumn.setCellValueFactory(new PropertyValueFactory<>("hasAnimal"));
        animalIDColumn.setCellValueFactory(new PropertyValueFactory<>("animalInCare"));


        profileButtonColumn.setCellFactory(column -> new TableCell<FosterFamily, Void>() {
            private final Button button = new Button("View");

            {
                button.setOnAction(event -> {
                    FosterFamily fosterFamily = getTableView().getItems().get(getIndex());
                    System.out.println("Opening profile: " + fosterFamily.getName());
                    ViewController.showFosterFamilyProfile(fosterFamily);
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
        profileButtonColumn.setSortable(false);
    }

    protected void loadData() {
        ObservableList<FosterFamily> fosterFamilyList = FXCollections.observableArrayList(model.getFosterFamilyMap().values());
        fosterFamilyTable.setItems(fosterFamilyList);
        fosterFamilyTable.getSortOrder().add(familyIDColumn);
        fosterFamilyTable.sort();
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }





    //      <TableView fx:id="fosterFamilyTable" prefHeight="520.0" prefWidth="800.0">
    //        <columns>
    //          <TableColumn fx:id="familyIDColumn" prefWidth="75.0" text="Image" />
    //          <TableColumn fx:id="nameColumn" prefWidth="75.0" text="Name" />
    //            <TableColumn fx:id="addressColumn" prefWidth="75.0" text="Address" />
    //            <TableColumn fx:id="hasChildrenColumn" prefWidth="75.0" text="Has children" />
    //            <TableColumn fx:id="hasAnimalColumn" prefWidth="75.0" text="Has animal" />
    //            <TableColumn fx:id="animalIDColumn" prefWidth="75.0" text="AnimalID" />
    //            <TableColumn fx:id="profileButtonColumn" prefWidth="75.0" text="Profile button" />
}
