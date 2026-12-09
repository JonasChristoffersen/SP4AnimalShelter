package org.animalshelter;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class DataParser {
    public HashMap<String, Employee> makeEmployeeMap(ResultSet rs) {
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

    public String[] animalToStringArrays(Animal animal) {
        return new String[]{animal.getName(), animal.getBreed(), animal.getImagePath(), animal.getSpecies(), String.valueOf(animal.getAnimalID()), String.valueOf(animal.getCheckIn())};
    }

}
