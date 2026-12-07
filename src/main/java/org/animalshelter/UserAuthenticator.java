package org.animalshelter;

public class UserAuthenticator {
    DBConnector dbConnector;

    public UserAuthenticator(DBConnector dbConnector) {
        this.dbConnector = dbConnector;
    }
}
