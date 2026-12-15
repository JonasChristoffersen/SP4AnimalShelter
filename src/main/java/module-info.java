module org.animalshelter {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;
    requires java.net.http;
    requires org.json;
    requires java.sql;
    requires spring.security.crypto;
    requires java.desktop;

    opens org.animalshelter to javafx.fxml;
    exports org.animalshelter;
    exports org.animalshelter.controllers;
    opens org.animalshelter.controllers to javafx.fxml;
}