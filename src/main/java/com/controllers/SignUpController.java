package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import com.model.QuestionApplication;
import com.model.Roles;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

public class SignUpController implements Initializable {

    @FXML
    private TextField DOB;
    @FXML
    private TextField Email;
    @FXML
    private TextField Email1;
    @FXML
    private TextField Email2;
    @FXML
    private TextField USCID;
    @FXML
    private ToggleButton btnUser1;
    @FXML
    private ToggleButton btnUser11;
    @FXML
    private ToggleButton btnUser111;
    @FXML
    @SuppressWarnings("unused")
    private Button btnRegister;
    @FXML
    @SuppressWarnings("unused")
    private Button btnLogin;
    @FXML
    @SuppressWarnings("unused")
    private VBox signUpBox;

    Alert alert = new Alert(Alert.AlertType.ERROR);
    ToggleGroup group = new ToggleGroup();

    @FXML
    @SuppressWarnings("unused")
    private TextField usernameField;
    private String selectedRole = "";

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Sign Up screen loaded.");

        btnUser1.setToggleGroup(group);
        btnUser11.setToggleGroup(group);
        btnUser111.setToggleGroup(group);
    }

    private String getSelectedRole() {
        if (group.getSelectedToggle() == btnUser1) {
            return "USER";
        }
        if (group.getSelectedToggle() == btnUser11) {
            return "STUDENT";
        }
        if (group.getSelectedToggle() == btnUser111) {
            return "EDITOR";
        }
        return "";
    }

    @FXML
    void login(ActionEvent event) throws IOException {
        System.out.println("Login Clicked");
        App.setRoot("login");
    }

    @FXML
    void register(ActionEvent event) throws IOException {
        String username = usernameField.getText().trim();
        String email = Email.getText().trim();
        String password = Email1.getText();
        String confirmPassword = Email2.getText();
        String dob = DOB.getText().trim();
        String uscID = USCID.getText().trim();
        String selectedRole = getSelectedRole();

        if (selectedRole.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || dob.isEmpty()) {
            showError("Please fill in all fields and select a role.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match.");
            return;
        }

        LocalDate dobDate;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
            dobDate = LocalDate.parse(dob, formatter);
        } catch (Exception e) {
            showError("Date of Birth must be in MM/dd/yyyy format.");
            return;
        }

        try {
            Roles roleEnum = Roles.valueOf(selectedRole);
            QuestionApplication app = QuestionApplication.getInstance();

            boolean success;
            if (uscID.isEmpty()) {
                success = app.mkAccount(username, password, dobDate, email, roleEnum);
            } else {
                success = app.mkAccount(username, password, dobDate, email, uscID, roleEnum);
            }

            if (success) {
                System.out.println("Account created successfully!");
                App.setRoot("Login");
            } else {
                showError("Failed to create account. Please try again.");
            }

        } catch (IllegalArgumentException e) {
            showError("Invalid role selection.");
        }
    }

    private void showError(String message) {
        alert.setContentText(message);
        alert.showAndWait();
        System.out.println(message);
    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("Login");
    }
}

//remember that if a role button is already toggled, then it should disable it's currently selected/toggled button.
//aka: if it's 0 0 0 (all off), then, should the user click Editor (0 0 1), the next one they select should disable editor (ex: 0 0 1 -> 0 1 1 !!! -> 0 1 0)
//probably just an if statement
//you're gonna do great!
