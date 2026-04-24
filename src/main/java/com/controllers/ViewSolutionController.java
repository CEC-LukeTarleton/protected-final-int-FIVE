package com.controllers;

import java.io.IOException;

import com.model.Solution;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ViewSolutionController {

    @FXML private Label solutionTitleLabel;
    @FXML private Label solutionUsernameLabel;
    @FXML private Label solutionContentLabel;

    public void setSolution(Solution solution) {
        solutionTitleLabel.setText(solution.getTitle());
        solutionUsernameLabel.setText("By: " + solution.getUsername());
        solutionContentLabel.setText(solution.getContent());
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

}

/*
* import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ViewSolutionController {

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Button btnlogout;

    @FXML
    private Label commentTextLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Label difficultyTag;

    @FXML
    private Label likesLabel;

    @FXML
    private Label questionLine1Label;

    @FXML
    private Label questionLine2Label;

    @FXML
    private Label questionTitleLabel;

    @FXML
    private Button repliesButton;

    @FXML
    private Button replyButton;

    @FXML
    private Pane rootPane;

    @FXML
    private Pane solutionCardPane;

    @FXML
    private Label solutionContentLabel;

    @FXML
    private TextField solutionInput;

    @FXML
    private Pane solutionPane;

    @FXML
    private Pane solutionPane1;

    @FXML
    private Pane solutionPane2;

    @FXML
    private Pane solutionPane3;

    @FXML
    private Label solutionTitleLabel;

    @FXML
    private Label solutionUsernameLabel;

    @FXML
    private Label tag1;

    @FXML
    private Label tag2;

    @FXML
    private Label usernameLabel;

}

 */