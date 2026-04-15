package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML private Label lblDateTime;
    @FXML private Label lblUsername;
    @FXML private Label lblRole;
    @FXML private Label lblLastQuestion;
    @FXML private Label lblProblemsSolved;
    @FXML private Label lblSolutionsAdded;

    public void initialize() {
        setDateTime();
        loadUserDate();
        loadDashboardData();
    }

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

    private void setDateTime() {
        // Code to set current date and time in lblDateTime
    }

    private void loadUserDate() {
        // Code to load user information in lblUsername, lblRank, etc.
    }

    private void loadDashboardData() {
        // Code to load dashboard statistics
    }
}