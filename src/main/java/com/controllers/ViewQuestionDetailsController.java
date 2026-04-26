package com.controllers;

import java.io.IOException;

import com.model.Comment;
import com.model.Question;
import com.model.QuestionApplication;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;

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
    private Label commentTextLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Button detailsBtn;

    @FXML
    private Label difficultyTag;

    @FXML
    private Label likesLabel;

    @FXML
    private Text questionDescription;

    @FXML
    private Label questionTitleLabel;

    @FXML
    private Label questionUsername;

    @FXML
    private Button repliesButton;

    @FXML
    private Button replyButton;

    @FXML
    private Pane rootPane;

    @FXML
    private Pane solutionCardPane;

    @FXML
    private Button solutionsBtn;

    @FXML
    private ImageView submitComment;

    @FXML
    private Label tag1;

    @FXML
    private Label tag2;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField writeAComment;

    @FXML
    private Text errorMessage;

    @FXML
    void addComment(MouseEvent event) {
        String commentContent = writeAComment.getText();
        String username = QuestionApplication.getInstance().getCurrentUser().getUsername();

        if (commentContent == null || commentContent.trim().isEmpty()) {
            errorMessage.setVisible(true); 
            return;
        }

        errorMessage.setVisible(false); // hide error

        Comment comment = new Comment(username, commentContent, 0.0);

        Question currentQuestion = QuestionApplication.getInstance().getCurrentQuestion();
        currentQuestion.addComment(comment);

        writeAComment.clear(); // clean input

        setUpComment(currentQuestion);
    }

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
    void goToLogin(ActionEvent event) {

    }

    @FXML
    void goToSolutions(ActionEvent event) throws IOException {
        App.setRoot("viewQuestionsSolutions");
    }

    @FXML
    public void initialize() {

        Question q = QuestionApplication.getInstance().getCurrentQuestion();

        if (q != null) {
            errorMessage.setVisible(false);
            setUpQuestion(q);
            setUpComment(q);

            //difficultyTag.setText(q.getDifficulty().toString());
        }
    }

    @FXML
    void setUpQuestion(Question q) {

        questionTitleLabel.setText(q.getTitle());
        questionUsername.setText("by " + q.getUsername());
        questionDescription.setText(q.getDescription());

        //difficultyTag.setText(q.getDifficulty().toString());
    }

    @FXML
    void setUpComment(Question q) {
        if (!q.getComments().isEmpty()) {
            commentTextLabel.setText(q.getComments().get(0).getContent());
            //dateLabel.setText(q.getComments().get(0).getTimestamp().toString()); //we dont properly store a date. so gonna have to hardcode this
            //because of time constraints :/
            usernameLabel.setText(q.getComments().get(0).getUsername());

            String likes = String.valueOf(q.getComments().get(0).getUpvotes());
            likesLabel.setText(likes);
        } else {
            commentTextLabel.setText("No comments yet.");
            dateLabel.setText("");
            usernameLabel.setText("");
        }
    }
}
