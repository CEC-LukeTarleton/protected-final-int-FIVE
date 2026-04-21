package com.controllers;

import java.io.IOException;

import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DashboardController {

    private User currentUser;

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Label userRole;

    @FXML
    private Label userStreak;

    @FXML
    private Label username;

    @FXML
    private Button btnlogout;

    @FXML
    private TextField questionINFO;

    @FXML
    void goToAddQuestion(ActionEvent event) {

    }

    @FXML
    void goToAllQuestions(ActionEvent event) {

    }

    @FXML
    void goToDashboard(ActionEvent event) {

    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login"); //maybe this should do smth else? idk what 


    }

    public void setUser(User user) {

        this.currentUser = user;

        // Update UI here
        username.setText(user.getUsername());
        
        String streak = String.valueOf(user.getStreak());
        userStreak.setText(streak);

        String role = String.valueOf(user.getRole());
        userRole.setText(role);

    }
}
