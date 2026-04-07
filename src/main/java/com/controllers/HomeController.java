package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.fxml.FXML;

import com.techhelp.App;


public class HomeController {

    @FXML
    private void goToLogin() throws IOException {
        App.setRoot("login");
    }
}
