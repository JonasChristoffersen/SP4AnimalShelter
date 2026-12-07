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
}

