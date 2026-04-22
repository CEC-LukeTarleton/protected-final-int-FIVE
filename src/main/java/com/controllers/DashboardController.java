package com.controllers;

import java.io.IOException;

import com.model.QuestionApplication;
import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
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

    @FXML
    void goToAllQuestions(MouseEvent event) {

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
}
