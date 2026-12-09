package org.animalshelter;

import java.sql.ResultSet;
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

    public HashMap<Integer, Cage> loadCages() {
        ResultSet rs = dbConnector.loadCage();
        return dataParser.makeCageMap(rs);
    }
}