package com.controllers;

import java.io.IOException;

import com.model.Difficulty;
import com.model.Question;
import com.model.QuestionList;
import com.techhelp.App;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewAllQuestionsController {

    @FXML
    private TableColumn<Question, Difficulty> DiffColumn;

    @FXML
    private TableColumn<Question, String> SolvedColumn;

    @FXML
    private TableColumn<Question, Question> TagsColumn;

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
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");

    }

    @FXML
    void goToLogin(ActionEvent event) {

    }

    public void initialize() {

        TitleColumn.setCellFactory(col -> new javafx.scene.control.TableCell<>() {

            private final javafx.scene.control.Label titleLabel = new javafx.scene.control.Label();
            private final javafx.scene.control.Label authorLabel = new javafx.scene.control.Label();
            private final javafx.scene.layout.VBox box = new javafx.scene.layout.VBox(titleLabel, authorLabel);

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    Question q = getTableView().getItems().get(getIndex());

                    titleLabel.setText(q.getTitle());
                    authorLabel.setText("by " + q.getUsername());

                    setGraphic(box);
                }
            }
        });

        DiffColumn.setCellValueFactory(new PropertyValueFactory<>("difficulty"));

        System.out.println(QuestionList.getInstance().getQuestionList().get(0).getTitle());

        SolvedColumn.setCellValueFactory(cellData -> {
            Question q = cellData.getValue(); //a question for each cell

            String text = "Solutions: " + String.valueOf(q.getSolutions().size() + "\nComments: " + String.valueOf(q.getComments().size()));

            return new javafx.beans.property.SimpleStringProperty(text);
        });

        loadQuestions();
    }

    public void loadQuestions() {

        ObservableList<Question> questions
                = FXCollections.observableArrayList(
                        QuestionList.getInstance().getQuestionList()
                );

        questionTABLE.setItems(questions);
    }

}
