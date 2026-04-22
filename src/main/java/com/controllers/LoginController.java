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

// This will match the Login screen
public class LoginController implements Initializable {

    @FXML
    private TextField txtUserName;
    @FXML
    private PasswordField txtPassWord;

    @FXML
    private TextField Email;
    @FXML
    private TextField DOB;
    @FXML
    private TextField USCID;

    @FXML
    private Button btnlogin;
    @FXML
    private Button btnHome;
    @FXML
    private Button btnDashBoard;
    @FXML
    private Button btnForgotPassword;
    @FXML
    private Button btnSignUp;

    @FXML
    void login(ActionEvent event) throws IOException {

        String username = txtUserName.getText();
        String password = txtPassWord.getText();

        QuestionApplication app = QuestionApplication.getInstance();
        User enteredUser = app.loginAccount(username, password);

        /**
         * Action that marks a inncorrect login as invalid
         */
        if (enteredUser == null) {
            System.out.println("Invalid Credientials."); //do smth with this in actual app
            return;
        }

        if (enteredUser.getUsername() == null || !enteredUser.getUsername().equals(username) || !enteredUser.getPassword().equals(password)) {
            System.out.println("Invalid Credientials."); //do something with this in actual app
            return;
        }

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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // TODO Auto-generated method stub
        System.out.println("Login screen loaded.");
    }

}
