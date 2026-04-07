package com.controllers;

import java.io.IOException;

import com.techhelp.App;

import com.gluonhq.charm.glisten.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import com.model.*;

public class LoginController {

    @FXML
    private Button btn_loginsecondaryButton;

    @FXML
    private javafx.scene.control.TextField txtPassWord;

    @FXML
    private javafx.scene.control.TextField txtUserName;

    @FXML
    void login(ActionEvent event) {

        System.out.println("im in login");

        String userName = txtUserName.getText();
        String password = txtPassWord.getText();
        System.out.println("Your name is " + userName);
        System.out.println("Your password is " + password);

    }

    @FXML
    private void back(ActionEvent event) throws IOException {
        App.setRoot("home"); // or whatever screen you want
    }

}
