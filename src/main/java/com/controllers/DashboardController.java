package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML
    private Label lblDateTime;
    @FXML
    private Label lblUsername;
    @FXML
    private Label lblRank;
    @FXML
    private Label lblLastQuestion;
    @FXML
    private Label lblProblemsSolved;
    @FXML
    private Label lblSolutionsAdded;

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
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(("yyyy-MM-dd HH:mm:ss"));
        lblDateTime.setText(LocalDateTime.now().format(formatter));
    }

    private void loadUserDate() {
        lblUsername.setText("BreadPriest"); // Replace with actual username
        lblRank.setText("🔥4 Student"); // Replace with actual rank
    }

    private void loadDashboardData() {
        lblLastQuestion.setText("Bubble Sorting Practice"); // Replace with actual last question
        lblProblemsSolved.setText("10"); // Replace with actual number of problems solved
        lblSolutionsAdded.setText("5"); // Replace with actual number of solutions added
    }
}