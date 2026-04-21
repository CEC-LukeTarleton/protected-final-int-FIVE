package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

//This will be the AllQuestions
public class QuestionsController {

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
    public void goToLogin() throws IOException {
        App.setRoot("login");
    }

    @FXML
    void Dashboard(ActionEvent event) throws IOException {
        App.setRoot("dashboard"); // or whatever screen you want
    }

    @FXML
    public void goToDashboard() throws IOException {
        App.setRoot("dashboard");
    }
}
