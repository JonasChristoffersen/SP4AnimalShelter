package org.animalshelter.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.animalshelter.AnimalShelter;
import org.animalshelter.Employee;

public class EmployeeListViewController {
    AnimalShelter model;

    @FXML
    private TableView<Employee> employeeTable;
    @FXML
    private TableColumn<Employee, Integer> employeeIDColumn;
    @FXML
    private TableColumn<Employee, String> nameColumn;
    @FXML
    private TableColumn<Employee, String> titleColumn;
    @FXML
    private TableColumn<Employee, Void> profileButtonColumn;

    public void initialize() {
        employeeIDColumn.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));

        profileButtonColumn.setCellFactory(column -> new TableCell<Employee, Void>() {
            private final Button button = new Button("See profile"); {
                button.setOnAction(event -> {
                    Employee employee = getTableView().getItems().get(getIndex());
                    System.out.println("Clicked employeeID:  " + employee.getEmployeeID());
                    SceneController.showEmployeeProfile(employee);
                    //Add a method here to perform assign of cage!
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
        /*assignAnimalColumn.setSortable(false);
        occupiedByColumn.setSortable(false);*/
    }

    public void loadData() {
        ObservableList<Employee> employeeList = FXCollections.observableArrayList(model.getEmployeeHashMap().values());
        employeeTable.setItems(employeeList);
    }

    public void setModel(AnimalShelter model) {
        this.model = model;
    }

    public int getEmployeeCount() {
        return employeeTable.getItems().size();
    }
}
