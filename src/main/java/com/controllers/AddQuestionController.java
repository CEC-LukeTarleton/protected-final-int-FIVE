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
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;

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

    @FXML
    private void openAddSectionPopup(ActionEvent event) {
        try {
            paneWithEverything.setEffect(new GaussianBlur(10));

            FXMLLoader loader = new FXMLLoader(App.class.getResource("addQuestionSection.fxml"));
            Parent root = loader.load();

            Stage popupStage = new Stage();
            popupStage.setTitle("Add Section");
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.setScene(new Scene(root));

            popupStage.setOnHidden(e -> paneWithEverything.setEffect(null));

            popupStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            paneWithEverything.setEffect(null);
        }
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
