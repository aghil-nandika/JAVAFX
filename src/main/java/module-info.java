module com.jfxapp.jfxapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.jfxapp.jfxapp to javafx.fxml;
    exports com.jfxapp.jfxapp;
    exports com.jfxapp.jfxapp.controller;
    opens com.jfxapp.jfxapp.controller to javafx.fxml;
}