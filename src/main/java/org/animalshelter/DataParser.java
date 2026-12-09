package org.animalshelter;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class DataParser {
    DBConnector dbConnector;
    BCryptPasswordEncoder encoder;

    public DataParser(DBConnector dbConnector) {
       this.dbConnector = dbConnector;
        encoder = new BCryptPasswordEncoder(5);
    }

    public String hashPassword(String password) {
        return encoder.encode(password);
    }

    public Boolean correct(String password1, String password2) {
        return encoder.matches(password1,password2);
    }


    public void createEmployee(String name, String username, String password) {
        String pas = encoder.encode(password); //TODO: ENCRYPT WITH BCCRYPT
        String sql = "INSERT INTO employees(name,username,password) values('"+name+ "','" + username + "','" + pas + "')";
        dbConnector.executeStatement(sql);
    }

    public HashMap<String, Employee> makeEmployeeMap() {
        String sql = "SELECT name, username, password,employee_id FROM employees";
        ResultSet rs = dbConnector.loadEmployee(sql);
        HashMap<String, Employee> employeeMap = new HashMap<>();

        while (true) {
            try {
                if (!rs.next()) break;

                String username = rs.getString("username");
                String name = rs.getString("name");
                String password = rs.getString("password");
                int employeeID = rs.getInt("employee_id");

                employeeMap.put(username, new Employee(name,employeeID,username,password));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return employeeMap;
    }

}
