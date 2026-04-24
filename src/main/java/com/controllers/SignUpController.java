package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import com.model.QuestionApplication;
import com.model.Roles;
import com.techhelp.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class SignUpController implements Initializable {

    @FXML private TextField DOB;
    @FXML private TextField Email;
    @FXML private TextField Email1;
    @FXML private TextField Email2;
    @FXML private TextField USCID;
    @FXML private Button btnUser1;
    @FXML private Button btnUser11;
    @FXML private Button btnUser111;
    @FXML @SuppressWarnings("unused") private Button btnRegister;
    @FXML @SuppressWarnings("unused") private Button btnLogin;
    @FXML @SuppressWarnings("unused") private VBox signUpBox;

    @FXML @SuppressWarnings("unused") private TextField usernameField;
    private String selectedRole = "";


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Sign Up screen loaded.");
    }

    private void handleToggle(String role, Button clickedButton) {
        if (selectedRole.equals(role)) {
            selectedRole = "";
            clickedButton.setOpacity(1.0);
        } else {
            if (btnUser1!= null) {
                btnUser1.setOpacity(1.0);
            }
            if (btnUser11 != null) {
                btnUser11.setOpacity(1.0);
            }
            if (btnUser111 != null) {
                btnUser111.setOpacity(1.0);
            }
            selectedRole = role;
            clickedButton.setOpacity(0.5);
        }
    }

    @FXML @SuppressWarnings("unused")
    void user(ActionEvent event) {
        handleToggle("User", btnUser1);
    }

    @FXML @SuppressWarnings("unused")
    void editor(ActionEvent event) {
        handleToggle("Editor", btnUser11);
    }

    @FXML @SuppressWarnings("unused")
    void register(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String email = Email.getText();
        String password = Email1.getText();
        String confirmPassword = Email2.getText();
        String dob = DOB.getText();
        String uscID = USCID.getText();

        if (selectedRole.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || dob.isEmpty() || uscID.isEmpty()) {
            System.out.println("Please fill in all fields and select a role.");
            return;
        }

        try {
            Roles roleEnum = Roles.valueOf(selectedRole);
            LocalDate dobDate = LocalDate.parse(dob);
            
            QuestionApplication app = QuestionApplication.getInstance();
            boolean success;

            if (uscID.trim().isEmpty()) {
                success = app.mkAccount(username, password, dobDate, email, roleEnum);
            } else {
                success = app.mkAccount(username, password, dobDate, email, uscID, roleEnum);
            }

            if (success) {
                System.out.println("Account created successfully!");
                App.setRoot("Login");
            } else {
                System.out.println("Failed to create account. Please try again.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input for date of birth or role.");
        }
    }

    @FXML @SuppressWarnings("unused")
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("Login");
    }
}

    //remember that if a role button is already toggled, then it should disable it's currently selected/toggled button.
    //aka: if it's 0 0 0 (all off), then, should the user click Editor (0 0 1), the next one they select should disable editor (ex: 0 0 1 -> 0 1 1 !!! -> 0 1 0)
    //probably just an if statement
    //you're gonna do great!