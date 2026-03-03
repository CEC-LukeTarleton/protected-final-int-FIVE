package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

public class User {
    // Attributes
    private String username;
    private String password;
    private String email;
    private String USCID;
    private ArrayList<Question> favoriteQuestion;
    private Roles Role;
    private UUID id;
    

    // Constructor
    public User(String username, String password, String email, String USCID, LocalDate DOB, Roles Role) {
        this.id = UUID.randomUUID(); //generate a new UUID if the user doesn't already have one
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
        this.Role = Role;
        this.favoriteQuestion = new ArrayList<>();
    }

    /**
     * If the user already has a UUID, read in that UUID.
     * @param id
     * @param username
     * @param password
     * @param email
     * @param USCID
     * @param DOB
     * @param Roles
     */
    public User(UUID id, String username, String password, String email, String USCID, LocalDate DOB, Roles Role) {

        this.id = id; //read in the UUID already assigned with this user.
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
        this.Role = Role;
        this.favoriteQuestion = new ArrayList<>();
        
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
        //make sure to use a UUID generator to generate a unique ID for each user and store that in the JSON file as well.
    
    }

    /**
     * Checks if the provided username or email and password match the user's credentials.
     * @param nameOrEmail The username or email of the user attempting to log in.
     * @param password The password provided for authentication.
     * @return True if the credentials match, false otherwise.
     */
    public boolean isMatch(String nameOrEmail, String password) {
        if(this.username.equals(nameOrEmail) || this.email.equals(nameOrEmail)) {
            return this.password.equals(password);
        }
        return false;
    }

    /**
     * Logs out the user by clearing any session or authentication data.
     * @return True if the logout was successful, false otherwise.
     */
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

    public ArrayList<Question> getFavoriteQuestions() {
        for(Question question: favoriteQuestion) {
            System.out.println(question.getTitle());
        }
        return favoriteQuestion;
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

