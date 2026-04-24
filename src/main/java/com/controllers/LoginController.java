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
import javafx.scene.layout.VBox;

// This will match the Login screen
public class LoginController implements Initializable {

    @FXML private TextField txtUserName;
    @FXML private PasswordField txtPassWord;
    @FXML private TextField Email;
    @FXML private TextField DOB;
    @FXML private TextField USCID;
    
    @FXML private Button btnlogin;
    @FXML private Button btnSignUp;
    @FXML private Button btnHome;
    @FXML private Button btnDashBoard;
    @FXML private Button btnForgotPassword;
    
    @FXML private VBox loginBox;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // TODO Auto-generated method stub
        System.out.println("Login screen loaded.");
    }

    @FXML
    void login(ActionEvent event) throws IOException {

        String username = txtUserName.getText();
        String password = txtPassWord.getText();

        QuestionApplication app = QuestionApplication.getInstance();
        User enteredUser = app.loginAccount(username, password);

        /**
         * Action that marks a incorrect login as invalid
         */
        if (enteredUser == null ||
            enteredUser.getUsername() == null ||
            !enteredUser.getUsername().equals(username) ||
            !enteredUser.getPassword().equals(password)) {

            System.out.println("Invalid Credientials.");
            return;
        }

        System.out.println("Login successful!");
        App.setRoot("Dashboard");

    }

    @FXML
    void signUp(ActionEvent event) throws IOException {
        System.out.println("Sign Up Clicked");
        App.setRoot("signUp");
    }

    /*
    * Action that goes to the home screen when the home button is clicked
     */
    @FXML
    void Home(ActionEvent event) throws IOException {
        App.setRoot("Dashboard"); // or whatever screen you want
    }

    /*
    * Action that goes to the student,editor, user screen when each button is clicked
     */
    @FXML
    void student(ActionEvent event) {
    }

    @FXML
    void editor(ActionEvent event) {
    }

    @FXML
    void user(ActionEvent event) {
    }
}
