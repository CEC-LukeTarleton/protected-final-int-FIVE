package com.controllers;

import com.model.Question;
import com.model.Solution;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ViewSolutionController {

    @FXML private Label solutionTitleLabel;
    @FXML private Label solutionUsernameLabel;
    @FXML private Label solutionContentLabel;

    public void setSolution(Solution solution) {
        solutionTitleLabel.setText(solution.getTitle());
        solutionUsernameLabel.setText("By: " + solution.getUsername());
        solutionContentLabel.setText(solution.getContent());
    }

}
