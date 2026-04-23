package com.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import com.model.Question;
import com.model.QuestionApplication;
import com.model.QuestionList;
import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class DashboardController {

    private User currentUser;

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Label btn_viewQuestionBtn;

    @FXML
    private Button btnlogout;

    @FXML
    private Label jumpBackInBtn;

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
    private Label Question1;

    @FXML
    private Label Question2;

    @FXML
    private Label Question3;

    @FXML
    private Label Question4;

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestion");

    }

    @FXML
    void goToAllQuestions(MouseEvent event) throws IOException {
        App.setRoot("allQuestions");

    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");

    }

    @FXML
    void goToPrevQuestion(MouseEvent event) {

    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login"); //maybe this should do smth else? idk what 

    }

    @FXML
    public void initialize() {
        User user = QuestionApplication.getInstance().getCurrentUser();
        if (user != null) {
            setUser(user);
            setUpProgressTab();
            setUpQuestionsMayLike();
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

        String questionINFO = "";

        if (questions.size() > 0) {

            questionINFO = questions.get(0).getTitle() + " by" + questions.get(0).getUsername()
                    + " | " + questions.get(0).getDifficulty() + " | " + questions.get(0).getLanguage();
            Question1.setText(questionINFO);
        }

        if (questions.size() > 1) {

            questionINFO = questions.get(1).getTitle() + " by" + questions.get(1).getUsername()
                    + " | " + questions.get(1).getDifficulty() + " | " + questions.get(1).getLanguage();
            Question2.setText(questionINFO);
        }

        if (questions.size() > 2) {

            questionINFO = questions.get(2).getTitle() + " by" + questions.get(2).getUsername()
                    + " | " + questions.get(2).getDifficulty() + " | " + questions.get(2).getLanguage();
            Question3.setText(questionINFO);
        }

        if (questions.size() > 3) {

            questionINFO = questions.get(3).getTitle() + " by" + questions.get(3).getUsername()
                    + " | " + questions.get(3).getDifficulty() + " | " + questions.get(3).getLanguage();
            Question4.setText(questionINFO);
        }

    }

    public void setUpPrevQuestion() {
    }
}
