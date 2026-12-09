package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Animal;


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
    private TableColumn<Animal, Void> profileButtonColumn;


    public void initialize() {
        imageColumn.setCellValueFactory(new PropertyValueFactory<>("imagePath"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("animalID"));
        breedColumn.setCellValueFactory(new PropertyValueFactory<>("breed"));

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

        profileButtonColumn.setCellFactory(column -> new TableCell<Animal, Void>() {
            private final Button button = new Button("Profile");
            {
                button.setOnAction(event -> {
                    Animal animal = getTableView().getItems().get(getIndex());
                    System.out.println("Opening profile: " + animal.getName());
                     SceneController.showAnimalProfile(animal);
                    //SceneController.showAnimalProfile(animal); //TODO: uncomment when animal profile view is done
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

    public void loadData() {
        animalTable.setItems(model.getAnimals());
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }

}

