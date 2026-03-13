package com.jfxapp.jfxapp.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {
    public static Stage stage;

    //dipanggil sekali di helloApplication sebagai jendela awal
    public static void setStage(Stage stage){
        SceneManager.stage = stage;
    }

    public static void switchTo(String fxmlFile) throws IOException{
        FXMLLoader loader = new FXMLLoader(
                SceneManager.class.getResource(
                        // ubah ini sesuai nama package folder kita
                        "/com/jfxapp/jfxapp/" + fxmlFile
                )
        );

        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
    }

}
