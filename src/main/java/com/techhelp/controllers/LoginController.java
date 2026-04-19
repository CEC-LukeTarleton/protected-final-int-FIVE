package com.techhelp.controllers;

import java.io.IOException;
import java.util.Optional;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;

public class LoginController {

    @FXML
    private Button btnlogin;

    @FXML
    private javafx.scene.control.TextField txtPassWord;

    @FXML
    private javafx.scene.control.TextField txtUserName;

    @FXML
    private Button btnHome;

    @FXML
    void login(ActionEvent event) {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Login");
        dialog.setHeaderText("Enter your username");
        dialog.setContentText("Username:");

        Optional<String> result = dialog.showAndWait();

        result.ifPresent(userName -> {
            System.out.println("User entered:" + userName);

            TextInputDialog passDialog = new TextInputDialog();
            passDialog.setTitle("Login");
            passDialog.setHeaderText("Enter your password");
            passDialog.setContentText("Password:");

            Optional<String> passResult = passDialog.showAndWait();

            passResult.ifPresent(password -> {
                System.out.println("User entered: " + password);
            });
        });
    }

    @FXML
    void Home(ActionEvent event) throws IOException {
        App.setRoot("home"); // or whatever screen you want
    }

}
