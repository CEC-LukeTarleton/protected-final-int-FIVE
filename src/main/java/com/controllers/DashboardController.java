package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML private javafx.scene.control.Button btn_logout;
    @FXML private Button btn_homeButton;
    @FXML private Button btn_allquestionsButton;
    @FXML private Button btn_SettingsButton;
    @FXML private Button btn_AboutUsButton;
    @FXML private ResourceBundle resources;
    @FXML private URL location;

    @FXML
    void initialize() {
        btn_homeButton.setOnAction(event -> {
            try {
                com.techhelp.App.setRoot("home");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        btn_logout.setOnAction(event -> {
            try {
                com.techhelp.App.setRoot("login");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        btn_allquestionsButton.setOnAction(event -> {
            try {
                com.techhelp.App.setRoot("allquestions");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    public class HomeController {

        @FXML
        private Button btnlogin;

        @FXML
        private Button btnHome;

        @FXML
        private Button btnDashBoard;
        
        @FXML
        public void goToHome() throws IOException {
            App.setRoot("home");
        }
        @FXML
        void Home(ActionEvent event) throws IOException {
            App.setRoot("home"); // or whatever screen you want
        }

        @FXML
        void Login(ActionEvent event) throws IOException {
            App.setRoot("login"); // or whatever screen you want
        }

        @FXML
        public void goToLogin() throws IOException {
            App.setRoot("login");
        }
    }

}