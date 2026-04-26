package com.controllers;

import java.io.IOException;

import com.model.Course;
import com.model.Difficulty;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;

public class AddQuestionController {

    @FXML
    private Button btnDashBoard1;

    @FXML
    private Button btnDashBoard11;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnPublish;

    @FXML
    private Button btnSaveAsDraft;

    @FXML
    private Button btn_addQuestion1;

    @FXML
    private Button btn_allQuestions1;

    @FXML
    private Button btnlogout1;

    @FXML
    private ChoiceBox<Course> course;

    @FXML
    private ChoiceBox<Difficulty> difficulty;

    @FXML
    private ChoiceBox<GoalTime> goalTime;

    @FXML
    private ChoiceBox<Language> language;

    @FXML
    private Pane paneWithEverything;

    @FXML
    private TextArea problemDescription;

    @FXML
    private TextArea solutionDescription;

    @FXML
    private TextField txtQuestionTitle;

    @FXML
    private Button btnAddSection;

    @FXML
    public void addSection(MouseButton event) throws IOException {
        App.setRoot("AddQuestionSection");
    }

    @FXML
    public void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
    }

    @FXML
    public void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestions");
    }

    @FXML
    public void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    public void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login");
    }
    
    @FXML
    public void goToProfile(ActionEvent event) throws IOException {
        App.setRoot("userInfo");
    }

    @FXML
    public void initialize() {
        difficulty.getItems().setAll(Difficulty.values());
        language.getItems().setAll(Language.values());
        goalTime.getItems().setAll(GoalTime.values());
        course.getItems().setAll(Course.values());

        btnDelete.setOnAction(this::handleDelete);
        btnSaveAsDraft.setOnAction(this::handleSaveAsDraft);
        btnPublish.setOnAction(this::handlePublish);
    }
    @FXML
    private void handleDelete(ActionEvent event) {
        clearFields();
    }
    @FXML
    private void handleSaveAsDraft(ActionEvent event){
        if (!validateInput()) {
            return;
        }
        Question question = createQuestionFromInput();
        System.out.println("Draft saved: " + question.getTitle());

        clearFields();
    }
    @FXML
    private void handlePublish(ActionEvent event) {
        if (!validateInput()) {
            return;
        }
        Question question = createQuestionFromInput();
        // Publish question
        System.out.println("Question published: " + question);
        clearFields();
    }

    private Question createQuestionFromInput() {
        return new Question("DefaultUser",
                txtQuestionTitle.getText(),
                problemDescription.getText(),
                null,
                language.getValue(),
                goalTime.getValue(),
                difficulty.getValue(),
                "N/A",
                false,
                course.getValue(),
                null,
                null,
                false);
    }

    private boolean validateInput() {
        return !txtQuestionTitle.getText().isEmpty()
                && difficulty.getValue() != null
                && language.getValue() != null;
    }

    private void clearFields() {
        txtQuestionTitle.clear();
        problemDescription.clear();
        solutionDescription.clear();
        difficulty.setValue(null);
        language.setValue(null);
        goalTime.setValue(null);
        course.setValue(null);
    }
}
