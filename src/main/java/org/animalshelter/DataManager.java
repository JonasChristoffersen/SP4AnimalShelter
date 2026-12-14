package org.animalshelter;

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

    public HashMap<String, Employee> loadEmployeeMap() {
        ResultSet rs = dbConnector.loadEmployees();
        return dataParser.rsToEmployeeMap(rs);
    }

    public void saveAnimal(Animal animal) {
        String[] animalData = dataParser.animalToStringArray(animal);
        dbConnector.insertAnimal(animalData);
    }

    public ArrayList<Animal> loadAnimalList() {
        ResultSet rs = dbConnector.loadAnimals();
        return dataParser.rsToAnimalList(rs);
    }

    public int getMaxAnimalID() {
        ResultSet rs = dbConnector.getMaxAnimalId();
        return dataParser.rsToMaxAnimalID(rs);
    }

    public int getMaxCageID() {
       ResultSet rs = dbConnector.getCageMaxId();
       return dataParser.rsToMaxCageID(rs);
    }


    public HashMap<Integer, Cage> loadCageMap(ArrayList<Animal> animals) {
        ResultSet rs = dbConnector.loadCage();
        return dataParser.rsToCageMap(rs, animals);
    }

    public HashMap<Integer, FosterFamily> loadFosterFamilyMap(ArrayList<Animal> animals) {
        ResultSet rs = dbConnector.loadFosterFamily();
        return dataParser.rsToFosterFamilyMap(rs, animals);
    }

    public void updateCage(Cage cage) {
        String[] cageData = dataParser.cageToStringArray(cage);
        dbConnector.updateCage(cageData);
    }
    public void saveCage(Cage cage) {
        String[] cageData = dataParser.cageToStringSave(cage);
        dbConnector.saveCage(cageData);
    }

    public void removeAnimal(Animal animal) {
        String[] animalArray = dataParser.animalToStringArray(animal);
        dbConnector.deleteAnimal(animalArray);
    }

    public int getMaxFosterFamilyID() {
        ResultSet rs = dbConnector.getMaxFosterFamilyID();
        return dataParser.rsToMaxFosterFamilyID(rs);
    }

    public void saveFosterFamily(FosterFamily fosterFamily) {
        String[] fosterFamilyData = dataParser.fosterFamilyToStringArray(fosterFamily);
        dbConnector.insertFosterFamily(fosterFamilyData);
        //        String[] animalData = dataParser.animalToStringArray(animal);
        //        dbConnector.insertAnimal(animalData);
    }

    public void deleteCage(Cage cage) {
        dbConnector.deleteCage(cage.getCageID());

    }
}