package org.animalshelter;

public class AuthenticateService {


    public boolean validateUser(Employee employee, String password ) {
        if(employee != null && employee.getPassword().equals(password)) {
            return true;
        }
        return false;
    }


}
