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

    //remember that if a role button is already toggled, then it should disable it's currently selected/toggled button.
    //aka: if it's 0 0 0 (all off), then, should the user click Editor (0 0 1), the next one they select should disable editor (ex: 0 0 1 -> 0 1 1 !!! -> 0 1 0)
    //probably just an if statement
    //you're gonna do great!
}
