package org.animalshelter.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.animalshelter.Animal;


public class AnimalProfileViewController {
    @FXML
    private Label nameText;
    @FXML
    private Label spiecesText;
    @FXML
    private Label breedText;
    @FXML
    private Label ageText;
    @FXML
    private Label weightText;
    @FXML
    private Label isChildFriendlyText;
    @FXML
    private Label checkInDateText;
    @FXML
    private Label idText;
    @FXML
    private ImageView profilePicture;
    @FXML
    private Label description;

    public void setAnimal(Animal animal) {
       nameText.setText(animal.getName());
       spiecesText.setText(animal.getSpecies());
       breedText.setText(animal.getBreed());
       ageText.setText(String.valueOf(animal.getAge()));
       weightText.setText(String.valueOf(animal.getWeight()));
       isChildFriendlyText.setText(String.valueOf(animal.getIsChildFriendly()));
       checkInDateText.setText(String.valueOf(animal.getCheckIn()));
       idText.setText(String.valueOf(animal.getAnimalID()));
       profilePicture.setImage(new Image(animal.getImagePath()));
       description.setText(animal.getDescription());

    }

    @FXML
    private void goBack() {
        SceneController.showAnimalList();
    }



}
