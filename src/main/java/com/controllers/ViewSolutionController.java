package com.controllers;

import java.io.IOException;

import com.model.Comment;
import com.model.Solution;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ViewSolutionController {

    @FXML
    private Label solutionTitleLabel;
    @FXML
    private Label solutionUsernameLabel;
    @FXML
    private Label solutionContentLabel;

    @FXML
    private TextField solutionCodeArea;

    @FXML
    private Pane commentsContainer;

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

}