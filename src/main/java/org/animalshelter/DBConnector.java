package org.animalshelter;

import java.sql.*;
import java.time.LocalDate;

public class DBConnector {
    Connection connection;
    Statement statement;

    public DBConnector() {
        connection = makeConnection();
        statement = makeStatement();
    }

    public Connection makeConnection() {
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


    public Statement makeStatement() {
        Statement stm = null;
        try {
            stm = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return stm;
    }


    public void executeStatement(String url) {
        try {
            statement.executeUpdate(url);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ResultSet loadEmployee() {
        String sql = "SELECT name, username, password,employee_id FROM employees";
        ResultSet rs = null;
        rs = exceuteStatement(rs, sql);
        return rs;
    }
    public ResultSet loadAnimal() {
        String sql = "SELECT * FROM animals";
        ResultSet rs = null;
        rs = exceuteStatement(rs, sql);
        return rs;
    }


    public ResultSet exceuteStatement(ResultSet rs, String sql) {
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

    public ResultSet getMaxAnimalId() {
        String sql = "SELECT MAX(animal_id) FROM animals;";
        ResultSet rs = null;
        rs = exceuteStatement(rs,sql);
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
        try {
            statement.executeUpdate(sql);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public ResultSet loadCage() {
        String sql = "SELECT cageSize, cageType, cageID, isAvailable, occupied_by FROM cages";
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

    public void updateCage(String[] cageData) {
        Integer occupiedBy = null;
        if (cageData[2] != null) {
            occupiedBy = Integer.parseInt(cageData[2]);
        }

        String sql = "UPDATE cages "
                + "SET isavailable = " + Boolean.parseBoolean(cageData[1]) + ", "
                + "occupied_by = " + occupiedBy
                + " WHERE cageid = " + Integer.parseInt(cageData[0]) + ";";

        try {
            statement.executeUpdate(sql);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}