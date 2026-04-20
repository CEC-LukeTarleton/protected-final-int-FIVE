package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.QuestionApplication;
import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class SignUpController implements Initializable {
    @FXML
    @SuppressWarnings("unused")
    private TextField usernameField;
    @Override

    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Sign Up screen loaded.");
    }

}
