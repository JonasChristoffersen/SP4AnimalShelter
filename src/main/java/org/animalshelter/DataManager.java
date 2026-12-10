package org.animalshelter;

import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

public class DataManager {
    private DBConnector dbConnector;
    private DataParser dataParser;

    public DataManager(DBConnector dbConnector, DataParser dataParser) {
        this.dbConnector = dbConnector;
        this.dataParser = dataParser;
    }

    public HashMap<String, Employee> loadEmployees() {
        ResultSet rs = dbConnector.loadEmployee();
        return dataParser.makeEmployeeMap(rs);
    }

    public void saveAnimal(Animal animal) {
        String[] animalData = dataParser.animalToStringArrays(animal);
        dbConnector.insertAnimal(animalData);
    }

    public ArrayList<Animal> loadAnimal() {
        ResultSet rs = dbConnector.loadAnimal();
        return dataParser.RsToAnimal(rs);
    }

    public int getNextID() {
        ResultSet rs = dbConnector.getMaxAnimalId();
        return dataParser.getMaxId(rs) + 1;
    }


    public HashMap<Integer, Cage> loadCages(ArrayList<Animal> animals) {
        ResultSet rs = dbConnector.loadCage();
        return dataParser.makeCageMap(rs, animals);
    }

    public void updateCage(Cage cage) {
        String[] cageData = dataParser.cageToStringArrays(cage);
        dbConnector.updateCage(cageData);
    }
}