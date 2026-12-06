package org.example.sp4javafx;

import java.util.Objects;

public class AuthenticateService {

    FindUser f = new FindUser();


    public User checkLogin(String username, String password) {
        if(f.returnUser(username).getPassword().equals(password)) {
            return f.returnUser(username);
        }
        return null;
    }

}
