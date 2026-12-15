package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.Animal;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Cage;
import org.animalshelter.DataManager;


public class AnimalListController {
    private AnimalShelter model;
    private DataManager dataManager;

    @FXML
    private TableView<Animal> animalTable;
    @FXML
    private TableColumn<Animal, Image> imageColumn;
    @FXML
    private TableColumn<Animal, String> nameColumn;
    @FXML
    private TableColumn<Animal, Integer> idColumn;
    @FXML
    private TableColumn<Animal, String> breedColumn;
    @FXML
    private TableColumn<Animal, Void> profileButtonColumn;
    @FXML
    private TableColumn<Animal, Void> deleteButtonColumn;


    public void initialize() {
        imageColumn.setCellValueFactory(new PropertyValueFactory<>("image"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("animalID"));
        breedColumn.setCellValueFactory(new PropertyValueFactory<>("breed"));

        deleteButtonColumn.setCellFactory(column -> new TableCell<Animal, Void>() {
                    private final Button deleteButton = new Button("Delete");
                    {
                        deleteButton.setOnAction(event -> {
                            Animal animal = getTableView().getItems().get(getIndex());
                            model.getAnimals().remove(animal);

                            for(Cage cage : model.getCageHashMap().values()) {
                                Animal occupant = cage.getOccupiedBy();
                                if (occupant != null && occupant.getAnimalID() == animal.getAnimalID()) {
                                    model.getUncagedAnimals().add(animal);
                                    cage.setOccupiedBy(null);
                                    dataManager.updateCage(cage);
                                }
                            }
                            dataManager.removeAnimal(animal);
                        });
                    }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(deleteButton);
                }
            }

        });


        imageColumn.setCellFactory(column -> new TableCell<Animal, Image>() {
            @Override
            protected void updateItem(Image image, boolean empty) {
                super.updateItem(image, empty);

                if (empty || image == null) {
                    setGraphic(null);
                } else {
                    try {
                        ImageView imageView = new ImageView(image);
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
            private final Button button = new Button("View");
            {
                button.setOnAction(event -> {
                    Animal animal = getTableView().getItems().get(getIndex());
                     ViewController.showAnimalProfile(animal);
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
        deleteButtonColumn.setSortable(false);
    }

    protected void loadData() {
        animalTable.setItems(model.getAnimals());
        animalTable.getSortOrder().add(idColumn);
        animalTable.sort();
    }

    protected void setModel(AnimalShelter model) {
        this.model = model;
    }

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }
}

