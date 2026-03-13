package com.jfxapp.jfxapp;

import com.jfxapp.jfxapp.util.SceneManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // passing sceneManager class nya kesini biar halaman diproses di scene manager.
        SceneManager.setStage(stage);
        SceneManager.switchTo("hello-view.fxml");
        stage.setTitle("Hello!");
        stage.show();
    }
}
