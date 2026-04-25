package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ViewQuestionDetailsController {

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Button btnlogout;

    @FXML
    void goToAddQuestion(ActionEvent event) {

    }

    @FXML
    void goToAllQuestions(ActionEvent event) {

    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");

    }

    @FXML
    void goToLogin(ActionEvent event) {

    }

}
