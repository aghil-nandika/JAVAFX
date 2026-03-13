package com.jfxapp.jfxapp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import com.jfxapp.jfxapp.service.DashHandler;

public class DashController {
    @FXML
    private Label welcomeText;

    private final  DashHandler dashHandler = new DashHandler();

    // dashcontroller ini yang menjembatani ui dengan logic nya. jadi apapun yang terkait dengan button
    // atau elemen lainnya akan di proses disini. sedangkan logic nya dilakukan di file berbeda.
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText(dashHandler.getToggleText());
    }
}
