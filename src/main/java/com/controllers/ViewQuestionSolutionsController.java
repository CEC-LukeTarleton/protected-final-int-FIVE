//this is the Solutions Tab on ViewQuestion (if needed?)
package com.controllers;

import java.io.IOException;

import com.model.Question;
import com.model.QuestionApplication;
import com.model.Solution;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class ViewQuestionSolutionsController {

    @FXML
    private Label questionTitleLabel;
    @FXML
    private Label likesLabel;
    @FXML
    private TextArea solutionDisplayArea;

    @FXML
    private Button detailsBtn;
    @FXML
    private Button solutionsBtn;
    @FXML
    private Button repliesButton;
    @FXML
    private Button btnDashBoard;
    @FXML
    private Button btn_allQuestions;
    @FXML
    private Button btn_addQuestion;
    @FXML
    private Button btnProfile;
    @FXML
    private Button btnlogout;

    //Check ListView for both Comments and Solutions

    @FXML
    public void initialize() {
        Question q = QuestionApplication.getInstance().getCurrentQuestion();

        if (q != null) {
            questionTitleLabel.setText(q.getTitle());
            loadFirstSolution(q);
        }
    }

    private void loadFirstSolution(Question q) {
        if (q.getSolutions() != null && !q.getSolutions().isEmpty()) {
            Solution sol = q.getSolutions().get(0);
            solutionDisplayArea.setText(sol.getContent());
            likesLabel.setText(String.valueOf((int) sol.getRating()));
            repliesButton.setText(sol.getComments().size() + " Replies");
        } else {
            solutionDisplayArea.setText("No solutions available for this question.");
        }
    }
    @FXML
    void goToDetails(ActionEvent event) throws IOException {
        App.setRoot("viewQuestion");
    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
    }

    @FXML
    void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestion");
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




