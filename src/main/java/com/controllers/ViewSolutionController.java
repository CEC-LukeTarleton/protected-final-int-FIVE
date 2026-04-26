package com.controllers;

import java.io.IOException;

import com.model.Comment;
import com.model.Solution;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ViewSolutionController {

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btnDashBoard1;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Button btnlogout;

    @FXML
    private Label commentTextLabel;

    @FXML
    private Pane commentsContainer;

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
    private Pane solutionCardPane;

    @FXML
    private TextField solutionCodeArea;

    @FXML
    private Label solutionContentLabel;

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

    public void setSolution(Solution solutionCodeArea2) {
        solutionTitleLabel.setText(solutionCodeArea2.getTitle());
        solutionUsernameLabel.setText("By: " + solutionCodeArea2.getUsername());
        solutionContentLabel.setText(solutionCodeArea2.getContent());

        solutionCodeArea.setText(solutionCodeArea2.getClass().getName());
        solutionCodeArea.setEditable(false);

        loadComments(solutionCodeArea2);
    }

    private void loadComments(Solution solutionCodeArea2) {
        commentsContainer.getChildren().clear();

        for (Comment comment : solutionCodeArea2.getComments()) {
            Label commentLabel = new Label(comment.getUsername() + ": " + comment.getContent());
            commentsContainer.getChildren().add(commentLabel);
        }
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

}
