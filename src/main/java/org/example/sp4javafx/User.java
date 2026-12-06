package org.example.sp4javafx;

public class User {
    private String name;
    private String userName;
    private String Password;

    public User(String name, String password, String userName) {
        this.name = name;
        Password = password;
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return Password;
    }
}
