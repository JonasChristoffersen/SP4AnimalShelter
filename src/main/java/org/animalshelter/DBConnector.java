package org.animalshelter;

import java.sql.*;
import java.time.LocalDate;

public class DBConnector {
    private Connection connection;
    private Statement statement;

    public DBConnector() {
        connection = makeConnection();
        statement = makeStatement();
    }

    private Connection makeConnection() {
        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        Connection con = null;

        try{
            con = DriverManager.getConnection(url,username,password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }

    private Statement makeStatement() {
        Statement stm = null;
        try {
            stm = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return stm;
    }

    public ResultSet loadEmployees() {
        String sql = "SELECT name, username, password,employee_id, is_admin FROM employees";
        return executeQuery(sql);
    }

    public ResultSet loadAnimals() {
        String sql = "SELECT * FROM animals";
        return executeQuery(sql);
    }

    public ResultSet loadCage() {
        String sql = "SELECT cageSize, cageType, cageID, isAvailable, occupied_by FROM cages";
        return executeQuery(sql);
    }

    public ResultSet loadFosterFamily() {
        String sql = "SELECT family_id, name, address, has_children, has_animal, animalid FROM foster_families";
        return executeQuery(sql);
    }

    public ResultSet getMaxAnimalId() {
        String sql = "SELECT MAX(animal_id) FROM animals;";
        return executeQuery(sql);
    }

    public ResultSet getCageMaxId() {
        String sql = "SELECT MAX(cageid) FROM cages;";
        return executeQuery(sql);
    }

    private ResultSet executeQuery(String sql) {
        ResultSet rs = null;
        try {
            statement.executeQuery(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        try {
            rs = statement.getResultSet();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rs;
    }

    public void insertAnimal(String[] animalData) {
        String sql = "INSERT INTO animals (name, breed, imagepath, species, animal_id, check_in_date, age, weight,is_child_friendly, description) " +
                "VALUES ('" + animalData[0] + "', '"
                + animalData[1] + "', '"
                + animalData[2] + "', '"
                + animalData[3] + "', '"
                + Integer.parseInt(animalData[4]) + "', '"
                + LocalDate.parse(animalData[5]) + "', '"
                + Integer.parseInt(animalData[6]) + "', '"
                + Double.parseDouble(animalData[7]) + "', '"
                + Boolean.parseBoolean(animalData[8]) + "', '"
                + animalData[9] + "');";
        executeUpdate(sql);
    }

    public void updateCage(String[] cageData) {
        Integer occupiedBy = null;
        if (cageData[2] != null) {
            occupiedBy = Integer.parseInt(cageData[2]);
        }

        String sql = "UPDATE cages "
                + "SET isavailable = " + Boolean.parseBoolean(cageData[1]) + ", "
                + "occupied_by = " + occupiedBy
                + " WHERE cageid = " + Integer.parseInt(cageData[0]) + ";";

        executeUpdate(sql);
    }

    public void saveCage(String[] cageData) {
        String sql = "INSERT INTO cages(cageid, cagesize, cagetype) VALUES('"
                + cageData[0] + "', '"
                + cageData[1] + "', '"
                + cageData[2] + "');";
        executeUpdate(sql);
    }

    private void executeUpdate(String sql) {
        try {
            statement.executeUpdate(sql);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void makeUser(String name, String username, String password, boolean isAdmin) {
        String sql = "INSERT INTO employees (name, username, password, is_admin) VALUES('"
                + name + "', '"
                + username + "', '"
                + password + "', '"
                + isAdmin + "');";
        executeUpdate(sql);
    }

    public ResultSet getMaxFosterFamilyID() {
        String sql = "SELECT MAX(family_id) FROM foster_families;";
        return executeQuery(sql);
    }
    public void deleteAnimal(String[] animal) {
        String sql = "DELETE FROM animals WHERE animal_id =" + animal[4];
        executeUpdate(sql);
    }


    public void insertFosterFamily(String[] fosterFamilyData) {
        String sql = "INSERT INTO foster_families (family_id, name, address, has_children, has_animal) " +
                "VALUES ('" + Integer.parseInt(fosterFamilyData[0]) + "', '"
                + fosterFamilyData[1] + "', '"
                + fosterFamilyData[2] + "', '"
                + Boolean.parseBoolean(fosterFamilyData[3]) + "', '"
                + Boolean.parseBoolean(fosterFamilyData[4]) + "');";
        executeUpdate(sql);
    }

    public void deleteCage(int cageID) {
        String sql = "DELETE FROM cages WHERE cageid = " + cageID;
        executeUpdate(sql);
    }

}