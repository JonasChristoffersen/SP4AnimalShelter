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
        String sql = "INSERT INTO animals (name, breed, imagepath, species, animal_id, check_in_date) " +
                "VALUES ('" + animalData[0] + "', '" + animalData[1] + "', '" + animalData[2] + "', '" + animalData[3] + "', '" + Integer.parseInt(animalData[4]) + "', '" + LocalDate.parse(animalData[5]) + "');";
        try {
            statement.executeUpdate(sql);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}

