package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

//This will be the userInfo panel
public class UserInfoController {

    @FXML
    private Button btnlogin;

    @FXML
    private Button btnHome;

    @FXML
    private Button btnDashBoard;

    @FXML
    void Login(ActionEvent event) throws IOException {
        App.setRoot("login"); // or whatever screen you want
    }


    @FXML
    private void goToLogin(ActionEvent event) throws IOException { //clicked on login button
        App.setRoot("login");
    }

    @FXML
    void Dashboard(ActionEvent event) throws IOException {
        App.setRoot("dashboard"); // or whatever screen you want
    }

    @FXML
    private void goToDashboard(ActionEvent event) throws IOException { //clicked on dashboard button
        App.setRoot("dashboard");
    }
}
