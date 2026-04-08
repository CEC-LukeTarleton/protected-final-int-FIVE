package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.fxml.FXML;


public class HomeController {

    @FXML
    public void goToLogin() throws IOException {
        App.setRoot("login");
    }

    @FXML
    public void goToDashboard() throws IOException {
        App.setRoot("dashboard");
    }
}

