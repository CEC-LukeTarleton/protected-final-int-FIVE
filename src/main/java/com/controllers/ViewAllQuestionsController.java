package com.controllers;

import com.model.Category;
import com.model.Difficulty;
import com.model.Question;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ViewAllQuestionsController {

    @FXML
    private TableColumn<Question, Difficulty> DiffColumn;

    @FXML
    private TableColumn<Question, Boolean> SolvedColumn;

    @FXML
    private TableColumn<Question, Category> TagsColumn;

    @FXML
    private TableColumn<Question, String> TitleColumn;

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Button btnlogout;

    @FXML
    private TextField questionINFO;

    @FXML
    private TableView<Question> questionTABLE;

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
    public void initialize() {

        // TitleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        // DiffColumn.setCellValueFactory(new PropertyValueFactory<>("difficulty"));
        // TagsColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        // //SolvedColumn.setCellValueFactory(new PropertyValueFactory<>("solved"));

        // loadQuestions();
    }

    // public void loadQuestions() {

    //     ObservableList<Question> questions
    //             = FXCollections.observableArrayList(
    //                     QuestionList.getInstance().getQuestionList()
    //             );

    //     questionTABLE.setItems(questions);
    // }

}
