package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class AddQuestionSectionController implements Initializable{

    // Background Pane with blur effect
    @FXML
    private Pane paneWithEverything;

    // Popup Container for adding question section
    @FXML private VBox popupContainer;

    @FXML private TextField txtSectionHeader;
    @FXML private TextArea txtSectionContent;

    // Nav and Action Buttons
    @FXML private Button btnSave;
    @FXML private Button btnCancel;
    @FXML private Button btnDashBoard1;
    @FXML private Button btn_addQuestion1;
    @FXML private Button btn_allQuestions1;
    @FXML private Button btnlogout1;
    @FXML private Button btnProfile;
    @FXML private Button btnAddSection;
    @FXML private Button btnAddSection1;
    @FXML private Button btnAddSection2;
    

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Apply Gaussian Blur to the background pane
        GaussianBlur blur = new GaussianBlur(10);
        paneWithEverything.setEffect(blur);
    }
    @FXML
    // Adding Question Section Logic
    private void openAddSectionPopup(ActionEvent event) {
        popupContainer.setVisible(true);
        paneWithEverything.setEffect(new GaussianBlur(20));
        paneWithEverything.setDisable(true);
    }

    // Cancel and Save Logic for Add Question Section
    @FXML
    void handleCancel(ActionEvent event) {
        popupContainer.setVisible(false);
        paneWithEverything.setEffect(new GaussianBlur(10));
        paneWithEverything.setDisable(false);
        txtSectionHeader.clear();
        txtSectionContent.clear();
    }

    @FXML
    void handleSave(ActionEvent event) {
        String header = txtSectionHeader.getText();
        String content = txtSectionContent.getText();

        if (header.isEmpty() || content.isEmpty()) {
            System.out.println("Please fill in both the section header and content.");
            return;
        }

        // Logic to add the new section to the current question would go here
        System.out.println("Section added!");
        handleCancel(event); // Close the popup after saving
    }

    // Nav Bar Logic
    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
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
