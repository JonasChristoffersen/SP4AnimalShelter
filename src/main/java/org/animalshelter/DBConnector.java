package org.animalshelter;

import java.sql.*;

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

    public ResultSet loadCage() {
        String sql = "SELECT cageSize, cageType, cageID, isAvailable, occupiedBy FROM cages";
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
}