package com.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.model.Difficulty;
import com.model.Question;
import com.model.QuestionApplication;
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

    private QuestionApplication questionApp = QuestionApplication.getInstance();

    @FXML
    private TableColumn<Question, Difficulty> DiffColumn;

    @FXML
    private TableColumn<Question, String> SolvedColumn;

    @FXML
    private TableColumn<Question, ArrayList<String>> TagsColumn;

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
    public void goToProfile(ActionEvent event) throws IOException {
        App.setRoot("userInfo");
    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login");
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
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");
    }

    public void initialize() {
        questionTABLE.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { //(use 2 if you want double click)
                Question selected = questionTABLE.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    try {
                        // store selected question in the QuestionApplication singleton for access in the viewQuestion controller
                        questionApp.getInstance().viewQuestion(selected);

                        App.setRoot("viewQuestion"); // your FXML name
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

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

                    titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
                    authorLabel.setStyle("-fx-text-fill: #B0B5D3; -fx-font-size: 12px;");

                    setGraphic(box);
                }
            }
        });

        DiffColumn.setCellValueFactory(new PropertyValueFactory<>("difficulty"));

        DiffColumn.setCellFactory(col -> new javafx.scene.control.TableCell<>() {

            private final javafx.scene.control.Label diffLabel = new javafx.scene.control.Label();

            {
                diffLabel.setStyle(
                        "-fx-text-fill: white;"
                        + "-fx-font-size: 14px;"
                        + "-fx-padding: 4 10 4 10;"
                        + "-fx-background-radius: 12;"
                );
            }

            @Override
            protected void updateItem(Difficulty item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setGraphic(null);
                    return;
                }

                setAlignment(javafx.geometry.Pos.TOP_CENTER); // centers the label 

                diffLabel.setText(item.toString());

                switch (item) { //change color based on how difficult the question is
                    case EASY:
                        diffLabel.setStyle(diffLabel.getStyle()
                                + "-fx-background-color: #18BE97;"); // green
                        break;

                    case CHALLENGING:
                        diffLabel.setStyle(diffLabel.getStyle()
                                + "-fx-background-color: #E19C00;"); // orange
                        break;

                    case HARD:
                        diffLabel.setStyle(diffLabel.getStyle()
                                + "-fx-background-color: #CF0E52;"); // red
                        break;
                }

                setGraphic(diffLabel);
            }
        });

        SolvedColumn.setCellValueFactory(cellData -> {
            Question q = cellData.getValue(); //a question for each cell

            String text = "Solutions: " + String.valueOf(q.getSolutions().size() + "\nComments: " + String.valueOf(q.getComments().size()));

            return new javafx.beans.property.SimpleStringProperty(text);
        });

        TagsColumn.setCellValueFactory(cellData
                -> new javafx.beans.property.SimpleObjectProperty<>(
                        cellData.getValue().getTags()
                )
        );

        TagsColumn.setCellFactory(col -> new javafx.scene.control.TableCell<>() {

            private final javafx.scene.layout.HBox container = new javafx.scene.layout.HBox();

            {
                container.setSpacing(8);
            }

            @Override
            protected void updateItem(ArrayList<String> tags, boolean empty) {
                super.updateItem(tags, empty);

                if (empty || tags == null) {
                    setGraphic(null);
                    return;
                }

                container.getChildren().clear();

                for (String tag : tags) {
                    javafx.scene.control.Label label = new javafx.scene.control.Label(tag);

                    label.setStyle(
                            "-fx-background-color: #4A90E2;"
                            + "-fx-text-fill: white;"
                            + "-fx-padding: 4 10 4 10;"
                            + "-fx-background-radius: 12;"
                    );

                    container.getChildren().add(label);
                }

                setGraphic(container);
                setAlignment(javafx.geometry.Pos.CENTER);
            }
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
