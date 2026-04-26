package com.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import com.model.Difficulty;
import com.model.Question;
import com.model.QuestionApplication;
import com.model.QuestionList;
import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class DashboardController {

    private User currentUser;
    private Question q1;
    private Question q2;
    private Question q3;
    private Question q4;

    @FXML
    private Label Question1;

    @FXML
    private Label Question2;

    @FXML
    private Label Question3;

    @FXML
    private Label Question4;

    @FXML
    private Button btnDashBoard1;

    @FXML
    private Button btnProfile;

    @FXML
    private Button btn_addQuestion1;

    @FXML
    private Button btn_allQuestions1;

    @FXML
    private Label btn_viewAllQuestions;

    @FXML
    private Button btnlogout1;

    @FXML
    private Label difficultyQ1;

    @FXML
    private Label difficultyQ2;

    @FXML
    private Label difficultyQ3;

    @FXML
    private Label difficultyQ4;

    @FXML
    private Label jumpBackInBtn;

    @FXML
    private Label prevQuestion;

    @FXML
    private TextField questionINFO;

    @FXML
    private Label questionsViewedNumber;

    @FXML
    private Label solutionsAddedNumber;

    @FXML
    private Label userRole;

    @FXML
    private Label userStreak;

    @FXML
    private Label username;

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestion");

    }

    @FXML //For Buttons
    void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML //For Labels that are click-able
    void goToAllQuestions(MouseEvent event) throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
    }

    @FXML
    void goToPrevQuestion(ActionEvent event) throws IOException {
        App.setRoot("viewQuestion");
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
    void goToQuestion(ActionEvent event) throws IOException {

        Object source = event.getSource();
        Question selected = null;

        if (source == Question1) {
            selected = q1;
        } else if (source == Question2) {
            selected = q2;
        } else if (source == Question3) {
            selected = q3;
        } else if (source == Question4) {
            selected = q4;
        }

        if (selected != null) {
            QuestionApplication.getInstance().viewQuestion(selected);
            App.setRoot("viewQuestion");
        }
    }

    @FXML
    public void initialize() {
        User user = QuestionApplication.getInstance().getCurrentUser();
        if (user != null) {
            setUser(user);
            setUpProgressTab();
            setUpQuestionsMayLike();
            setUpPrevQuestion();
        } else {
            System.out.println("No user is currently logged in.");
        }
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

    public void setUpProgressTab() {

        questionsViewedNumber.setText(String.valueOf(this.currentUser.getQuestionsViewed()));
        solutionsAddedNumber.setText(String.valueOf(this.currentUser.getSolutionsAdded()));

    }

    /**
     * This will set up the questions you may like section. This method will
     * shuffle the questions and then display the first 4 questions in the list.
     * If there are less than 4 questions, it will display as many as there are.
     */
    public void setUpQuestionsMayLike() {

        ArrayList<Question> questions = QuestionList.getInstance().getQuestions();

        //shuffle questions
        Collections.shuffle(questions);

        if (questions.size() > 0) {
            q1 = questions.get(0);

            Question1.setText(q1.getTitle());
            styleDifficulty(difficultyQ1, q1.getDifficulty());
        }

        if (questions.size() > 1) {
            q2 = questions.get(1);

            Question2.setText(q2.getTitle());
            styleDifficulty(difficultyQ2, q2.getDifficulty());
        }

        if (questions.size() > 2) {
            q3 = questions.get(2);

            Question3.setText(q3.getTitle());
            styleDifficulty(difficultyQ3, q3.getDifficulty());
        }

        if (questions.size() > 3) {
            q4 = questions.get(3);

            Question4.setText(q4.getTitle());
            styleDifficulty(difficultyQ4, q4.getDifficulty());
        }
    }

    public void setUpPrevQuestion() {
        Question prevQ = this.currentUser.getLastViewedQuestion();

        if (prevQ != null) {
            prevQuestion.setText(prevQ.getTitle());
        } else {
            prevQuestion.setText("No previous question");

        }
    }

    // UI Stlying for difficulty labels
    private void styleDifficulty(Label label, Difficulty diff) {

        label.setText(diff.toString());

        switch (diff) {
            case EASY:
                label.setStyle("-fx-background-color: #18BE97; -fx-text-fill: white; -fx-padding: 4 10; -fx-font-size: 22; -fx-background-radius: 12;");
                break;

            case CHALLENGING:
                label.setStyle("-fx-background-color: #E19C00; -fx-text-fill: white; -fx-padding: 4 10; -fx-font-size: 22; -fx-background-radius: 12;");
                break;

            case HARD:
                label.setStyle("-fx-background-color: #CF0E52; -fx-text-fill: white; -fx-padding: 4 10; -fx-font-size: 22; -fx-background-radius: 12;");
                break;
        }
    }

    @FXML
    private void handleViewProfile(ActionEvent event) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/userInfo.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

}
