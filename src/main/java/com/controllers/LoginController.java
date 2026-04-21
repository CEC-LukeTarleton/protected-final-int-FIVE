package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.QuestionApplication;
import com.model.User;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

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

        //this essentially loads the dashboard controller into the variable 'controller', then that passes the current user into  
        //dashboard, so that the current user's name can be displayed in the actually app, as well as all their information.
        
        //^^^^^ we will probably need this everywhere, now that i think about it.
        
        FXMLLoader loader = new FXMLLoader(App.class.getResource("Dashboard.fxml"));
        Parent root = loader.load();

        // Get controller
        DashboardController controller = loader.getController();

        // Pass user 👇
        controller.setUser(enteredUser);

        // Switch scene
        Stage stage = (Stage) btnlogin.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
        App.setRoot("Dashboard"); // Swaps to dashboard when success

    }

    @FXML
    void signUp(ActionEvent event) throws IOException {
        System.out.println("Sign Up Clicked");
        App.setRoot("dashboard");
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
