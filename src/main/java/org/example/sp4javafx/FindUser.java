package org.example.sp4javafx;

public class FindUser {
    private User Andreas;

    public FindUser() {
        Andreas = new User("Andreas", "Simonsen","Andreas");
    }

    public User returnUser(String name) {
        if(Andreas.getUserName().equals(name)) {
            return Andreas;
        }
        return null;
    }

}
