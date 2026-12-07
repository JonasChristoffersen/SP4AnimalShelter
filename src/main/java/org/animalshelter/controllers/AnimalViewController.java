package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Animal;

import java.util.Objects;


public class AnimalViewController {
    AnimalShelter model;
    @FXML
    private TableView<Animal> animalTable;
    @FXML
    private TableColumn<Animal, String> imageColumn;
    @FXML
    private TableColumn<Animal, String> nameColumn;
    @FXML
    private TableColumn<Animal, Integer> idColumn;
    @FXML
    private TableColumn<Animal, String> breedColumn;
    @FXML
    private TableColumn<Animal, Integer> profileButtonColumn;

    public AnimalViewController() {
    }

    public void initialize() {
        imageColumn.setCellValueFactory(new PropertyValueFactory<>("imagePath"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("animalID"));
        breedColumn.setCellValueFactory(new PropertyValueFactory<>("breed"));
        //profileButtonColumn.setCellValueFactory(new PropertyValueFactory<>(""));

        imageColumn.setCellFactory(column -> new TableCell<Animal, String>() {
            @Override
            protected void updateItem(String path, boolean empty) {
                super.updateItem(path, empty);

                if (empty || path == null) {
                    setGraphic(null);
                } else {
                    try {
                        ImageView imageView = new ImageView(
                                new Image(getClass().getResourceAsStream(path)));
                        imageView.setFitWidth(40);
                        imageView.setFitHeight(40);
                        imageView.setPreserveRatio(true);
                        setGraphic(imageView);
                    } catch (NullPointerException e) {
                        setGraphic(null);
                    }
                }
            }
        });
    }


    public void loadData() {
        animalTable.setItems(model.getAnimals());
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }



}

