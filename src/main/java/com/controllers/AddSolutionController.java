package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AddSolutionController implements Initializable {

    @FXML private TextArea txtSolution;
    @FXML private TextField txtLanguage;
    
    @FXML private Button btnSaveSolution;
    @FXML private Button btnCancel;
    @FXML private Button btnHome;
    @FXML private Button btnDashBoard;
    @FXML private Button btn_addQuestion;
    @FXML private Button btn_allQuestions;
    @FXML private Button btnlogout;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Add Solution screen loaded.");
    }

    @FXML
    void handleSaveSolution(ActionEvent event) throws IOException {
        String content = txtSolution.getText();
        String language = txtLanguage.getText();

        if (content.isEmpty() || language.isEmpty()) {
            System.out.println("Please fill in both the solution and the language.");
            return;
        }

        // Logic to add solution to the current question would go here
        System.out.println("Solution saved!");
        App.setRoot("Dashboard");
    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
    }

    @FXML
    void goToHome(ActionEvent event) throws IOException {
        App.setRoot("home");
    }

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestion");
    }

    @FXML
    void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login");

    }
    @FXML
    public void goToProfile(ActionEvent event) throws IOException {
        App.setRoot("userInfo");
    }

    @FXML
    void cancel(ActionEvent event) throws IOException {
        // Return to the dashboard or previous question view
        App.setRoot("Dashboard");
    }
}