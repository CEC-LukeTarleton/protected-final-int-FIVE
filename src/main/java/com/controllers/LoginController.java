package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

import com.model.*;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;

public class LoginController implements Initializable {

    @FXML
    private Button btnlogin;

    @FXML
    private javafx.scene.control.TextField txtPassWord;

    @FXML
    private javafx.scene.control.TextField txtUserName;

    @FXML
    private Button btnHome;

    @FXML
    void login(ActionEvent event) throws IOException{

        // TextInputDialog dialog = new TextInputDialog();
        // dialog.setTitle("Login");
        // dialog.setHeaderText("Enter your username");
        // dialog.setContentText("Username:");

        // Optional<String> result = dialog.showAndWait();

        // result.ifPresent(userName -> {
        //     System.out.println("User entered:" + userName);
        
        // TextInputDialog passDialog = new TextInputDialog();
        // passDialog.setTitle("Login");
        // passDialog.setHeaderText("Enter your password");
        // passDialog.setContentText("Password:");

        // Optional<String> passResult = passDialog.showAndWait();

        //     passResult.ifPresent(password -> {
        //         System.out.println("User entered: " + password);
        //     });
        // }); commented this, this creates the lil window; idk if we want this

        String username = txtUserName.getText();
        String password = txtPassWord.getText();

        QuestionApplication app = new QuestionApplication();

        User enteredUser = app.loginAccount(username, password);

        if (enteredUser.getUsername() == null || !enteredUser.getUsername().equals(username) && !enteredUser.getPassword().equals(password)) {
            System.out.println("Invalid Credientials.");
        }

        App.setRoot("home");
        
    }

    @FXML
    void Home(ActionEvent event) throws IOException {
        App.setRoot("home"); // or whatever screen you want
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'initialize'");
    }

}
