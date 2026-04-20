package com.controllers;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import com.techhelp.App;
import com.model.Difficulty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.*;
import javafx.scene.control.*;

public class AddQuestionController {
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnSaveAsDraft;
    @FXML
    private Button btnPublish;

    @FXML
    private TextField txtQuestionTitle;
    @FXML
    private TextArea problemDescription;
    @FXML
    private TextArea solutionDescription;

    @FXML
    private ChoiceBox<Difficulty> difficulty;

    @FXML
    public void initialize() {
        difficulty.getItems().setAll(Difficulty.values());
    }
}
