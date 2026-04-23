package com.controllers;

import com.model.Question;
import com.model.Solution;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ViewSolutionController {

    // SideBar Buttons
    @FXML private Button dashboardButton;
    @FXML private Button questionsButton;
    @FXML private Button addQuestionsButton;

    // Question headers
    @FXML private Label questionTitleLabel;
    @FXML private Label questionLine1Label;
    @FXML private Label difficultyTag;
    @FXML private Label tag1;
    @FXML private Label tag2;

    // Solution panes
    @FXML private Button solutionPane;
    @FXML private Pane solutionPane1;
    @FXML private Pane solutionPane2;
    @FXML private Pane solutionPane3;

    // Comment section
    @FXML private Pane solutionCardPane;
    @FXML private TextField solutionInput;

    private Question currentQuestion;

    @FXML
    public void initialize() {
        // Initialize the view with the current question's detailS

    }

    public void setQuestion(Question question) {
        this.currentQuestion = question;
        
        questionTitleLabel.setText(question.getTitle());
        questionLine1Label.setText(question.getDescription());

        difficultyTag.setText(question.getDifficulty().toString());
        tag1.setText(question.getTitle());
        tag2.setText(question.getTitle());

        loadSolutions();
        loadComments();
    }

    private void loadSolutions() {
        solutionPane1.getChildren().clear();
        solutionPane2.getChildren().clear();
        solutionPane3.getChildren().clear();

        for (int i = 0; i < currentQuestion.getSolutions().size(); i++) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/solution_card.fxml"));
                Pane solutionCard = loader.load();
                ViewSolutionController controller = loader.getController();
                controller.setData(currentQuestion.getSolutions().get(i));

                solutionCardPane.getChildren().add(solutionCard);
            } catch (Exception e) {                
                e.printStackTrace();
            }
        }
    }

    private void loadComments(Question question) {
        // Implement comment loading logic here
    }

}
