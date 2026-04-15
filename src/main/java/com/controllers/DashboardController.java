package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML
    private Button btnlogout;
    @FXML
    private Button btnAllQuestions;
    @FXML
    private Button btnAddQuestion;
    @FXML
    private Button btnHome;

    @FXML
    private Button btnlogin;

    @FXML
    private Button btnHome1;

    @FXML
    private Button btnDashBoard;

    @FXML
    public void goToHome() throws IOException {
        App.setRoot("home");
    }

    @FXML
    private void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allquestions"); // or whatever screen you want
    }

    @FXML
    private void Logout(ActionEvent event) throws IOException {
        App.setRoot("logout"); // or whatever screen you want
    }

    @FXML
    private void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addquestion");
    }
}