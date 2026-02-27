package com.techhelp;

import java.time.LocalDate;
import java.util.ArrayList;

public class User{
    // Attributes
    private String username;
    private String password;
    private String email;
    private String USCID;
    private ArrayList<Question> favoriteQuestion;
    private role Roles;

    // Constructor
    private User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // Account Login Methods (Overloaded)
    public boolean loginAccount(String username, String password) {
        return false;
    }

    public boolean loginAccountByEmail(String email, String password) {
        return false;
    }

    public boolean loginAccountByUSCID(String USCID, String password) {
        return false;
    }

    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
    
    }

    public boolean isMatch(String nameOrEmail, String password) {
        return false;
    }

    public boolean logout() {
        return false;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    // Favorite Question Methods
    public void addFavoriteQuestion(Question question) {
    }

    public void removeFavoriteQuestion(Question question) {
    }

    public ArrayList<Question> viewFavoriteQuestion(Question question) {
        return new ArrayList<>();
    }

    public Question getPreviousQuestion(Question question) {
        return null;
    }

    // Role / Admin Methods
    public boolean isAdmin() {
        return true;
    }

    public boolean isEditor() {
        return true;
    }

    public void approveUser() {
    }

    public void removeUser() {
    }

    public void verifySolution() {
    }

}

