package com.controllers;

import java.io.IOException;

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
import javafx.stage.Stage;


public class UserInfoController {


    // Profile Header Labels
    @FXML private Label mainUsernameLabel; // The large text "BreadPriest"
    @FXML private Label streakLabel;       // The fire emoji streak text


    // User Detail Labels (Add fx:id to these in your FXML to update them dynamically)
    @FXML private Label detailUsername;
    @FXML private Label detailEmail;
    @FXML private Label detailDOB;
    @FXML private Label detailUSCID;
    @FXML private Label userRole;

    // Navigation Buttons
    @FXML private Button btnDashBoard1;
    @FXML private Button btn_addQuestion1;
    @FXML private Button btn_allQuestions1;
    @FXML private Button btnlogout1;
    @FXML private Button btnProfile;


    @FXML
    public void initialize() {
        // Code here runs when the page loads
        // You could fetch data from a Database or User session here

        // Get the current user from your application
        User currentUser = null; // Replace with actual user retrieval logic

        if (currentUser != null) {
            mainUsernameLabel.setText(currentUser.getUsername());
            streakLabel.setText("🔥 " + currentUser.getStreak() + " day streak!");

            detailUsername.setText("Username: " + currentUser.getUsername());
            detailEmail.setText("Email: " + currentUser.getEmail());
            detailDOB.setText("DOB: " + (currentUser.getDOB() != null ? currentUser.getDOB().toString() : "N/A"));
            detailUSCID.setText("USCID: " + (currentUser.getUSCID() != null ? currentUser.getUSCID() : "N/A"));
            userRole.setText("Role: " + currentUser.getRole());
        } else {
            mainUsernameLabel.setText("No user logged in");
            System.out.println("No user is currently logged in.");
        }
    }

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException{
        App.setRoot("addQuestion");
    }

    @FXML
    void goToAllQuestions(ActionEvent event) throws IOException{
        App.setRoot("allQuestions");
    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException{
        App.setRoot("Dashboard");
    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException{
        App.setRoot("login");
    }

    @FXML
    void goToProfile(ActionEvent event) throws IOException{
        App.setRoot("userInfo");
    }

    @FXML
    private void handleDashboardNav(ActionEvent event) throws IOException {
        switchScene(event, "dashboard.fxml");
    }


    @FXML
    private void handleQuestionsNav(ActionEvent event) throws IOException {
        switchScene(event, "questions.fxml");
    }


    @FXML
    private void handleAddQuestionNav(ActionEvent event) throws IOException {
        switchScene(event, "add_question.fxml");
    }


    @FXML
    private void handleEditProfile(ActionEvent event) {
        System.out.println("Opening Edit Profile Menu...");
        // Implement logic to show a popup or switch to an edit form
    }


    @FXML
    private void handleLogout(ActionEvent event) throws IOException {
        System.out.println("Logging user out...");
        switchScene(event, "login.fxml");
    }


    // Helper method to keep navigation code clean
    private void switchScene(ActionEvent event, String fxmlFile) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

}

