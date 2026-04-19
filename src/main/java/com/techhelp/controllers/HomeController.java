package com.techhelp.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomeController {

    @FXML
    private Button btnlogin;

    @FXML
    private Button btnHome;

    @FXML
    private Button btnDashBoard;

    @FXML
    public void goToLogin() throws IOException {
        App.setRoot("login");
    }

    @FXML
    public void goToDashboard() throws IOException {
        App.setRoot("dashboard");
    }
}
