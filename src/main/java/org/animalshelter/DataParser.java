package org.animalshelter;

public class DataParser {
    DBConnector dbConnector;

    public DataParser() {
        dbConnector = new DBConnector();
    }


    public void createEmployee(String name, String username, String password) {
        String pas = password; //TODO: ENCRYPT WITH BCCRYPT
        String sql = "INSERT INTO employees(name,username,password) values('"+name+ "','" + username + "','" + pas + "')";
        dbConnector.executeStatement(sql);
    }

    public Employee getEmployee(String username) {

    }
}
