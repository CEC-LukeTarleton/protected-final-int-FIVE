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

public class LoginController implements Initializable{

    @FXML private TextField txtUserName;
    @FXML private PasswordField txtPassWord;
    
    @FXML private TextField Email;
    @FXML private TextField DOB;
    @FXML private TextField USCID;

    @FXML private Button btnlogin;
    @FXML private Button btnHome;
    @FXML private Button btnDashBoard;
    @FXML private Button btnForgotPassword;
    @FXML private Button btnSignUp;


    @FXML
    void login(ActionEvent event) throws IOException {

        // TextInputDialog dialog = new TextInputDialog();
        // dialog.setTitle("Login");
        // dialog.setHeaderText("Enter your username");
        // dialog.setContentText("Username:");

        // Optional<String> result = dialog.showAndWait();

        // result.ifPresent(userName -> {
            // System.out.println("User entered:" + userName);
        
        // TextInputDialog passDialog = new TextInputDialog();
        // passDialog.setTitle("Login");
        // passDialog.setHeaderText("Enter your password");
        // passDialog.setContentText("Password:");

        // Optional<String> passResult = passDialog.showAndWait();

        // passResult.ifPresent(password -> {
                // System.out.println("User entered: " + password);
            // });
        // }); commented this, this creates the lil window; idk if we want this

        String username = txtUserName.getText();
        String password = txtPassWord.getText();

        QuestionApplication app = new QuestionApplication();
        User enteredUser = app.loginAccount(username, password);

        if (enteredUser.getUsername() == null || !enteredUser.getUsername().equals(username) && !enteredUser.getPassword().equals(password)) {
            System.out.println("Invalid Credientials.");
        }
       // App.setRoot("dashboard"); // Swaps to dashboard when success

    }

    @FXML
    void signUp(ActionEvent event) throws IOException{
        System.out.println("Sign Up Clicked");
        App.setRoot("dashboard");
    }
    @FXML
    void forgotPassword(ActionEvent event) {
        System.out.println("Forgot Password Clicked");
    }

    /*
    * Action that goes to the home screen when the home button is clicked
     */
    @FXML
    void Home(ActionEvent event) throws IOException {
        App.setRoot("home"); // or whatever screen you want
    }

    /*
    * Action that goes to the student,editor, user screen when each button is clicked
     */
    @FXML void student(ActionEvent event) {}
    @FXML void editor(ActionEvent event) {}
    @FXML void user(ActionEvent event) {}

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // TODO Auto-generated method stub
        System.out.println("Login screen loaded.");
    }

}
