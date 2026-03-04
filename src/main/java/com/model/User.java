package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

// Hello

public class User{
    // Attributes
    private String username;
    private String password;
    private String email;
    private String USCID;
    private ArrayList<Question> favoriteQuestion;
    private Roles Roles;
    private UUID id;
    private LocalDate DOB;
    

    // Constructor
    public User(String username, String password, String email, String USCID, LocalDate DOB, Roles Roles) {
        this.id = UUID.randomUUID(); //generate a new UUID if the user doesn't already have one
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
        this.Roles = Roles;
        this.favoriteQuestion = new ArrayList<>();
        this.DOB = DOB;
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
    public User(UUID id, String username, String password, String email, String USCID, LocalDate DOB, Roles Roles) {

        this.id = id; //read in the UUID already assigned with this user.
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
        this.DOB = DOB;
        this.Roles = Roles;
        this.favoriteQuestion = new ArrayList<>();

        
    }

    /**
     * A user may not be a USC student, so overload a constructor that accounts for that.
     * @param id
     * @param username
     * @param password
     * @param email
     * @param DOB
     * @param Roles
     */
    public User(UUID id, String username, String password, String email, LocalDate DOB, Roles Roles) {

        this.id = id; //read in the UUID already assigned with this user.
        this.username = username;
        this.password = password;
        this.email = email;
        this.DOB = DOB;
        this.Roles = Roles;
        this.favoriteQuestion = new ArrayList<>();
        
    }
    // Account Login Methods (Overloaded)
    public boolean loginAccount(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public boolean loginAccountByEmail(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public boolean loginAccountByUSCID(String USCID, String password) {
        return this.USCID.equals(USCID) && this.password.equals(password);
    }

    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
    }

    public boolean isMatch(String nameOrEmail, String password) {
        // case sensitivity
        boolean isMatch = this.username.equalsIgnoreCase(nameOrEmail) || this.email.equalsIgnoreCase(nameOrEmail);
        boolean isPasswordMatch = this.password.equals(password);
        return isMatch && isPasswordMatch;
    }

    public boolean logout() {
        return true;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getUSCID() {
        return USCID;
    }

    public UUID getGenUUID() {
        return id;
    }

    public LocalDate getDOB() {
        return DOB;
    }

    public Roles getRole() {
        return Roles;
    }

    // Favorite Question Methods
    public void addFavoriteQuestion(Question question) {
        if(!favoriteQuestion.contains(question)) {
            favoriteQuestion.add(question);
        }
    }

    public void removeFavoriteQuestion(Question question) {
        favoriteQuestion.remove(question);
    }

    public ArrayList<Question> viewFavoriteQuestion(Question question) {
        return new ArrayList<>(favoriteQuestion);
    }

    public ArrayList<Question> getFavoriteQuestions() {
        return favoriteQuestion;
    }

    /**
     * Returns the question that appears immediately before the given question
     * in the user's viewing history.
     * @param question
     * @return
     */
    public Question getPreviousQuestion(Question question) {
        int index = favoriteQuestion.indexOf(question);
        if(index > 0) {
            return favoriteQuestion.get(index - 1);
        }
        return null;
    }

    // Role / Admin Methods
    public boolean isAdmin() {
        return this.Roles == Roles.ADMIN;
    }

    public boolean isEditor() {
        return this.Roles == Roles.EDITOR;
    }

    public void approveUser() {
        if(isAdmin()) {
            // logic to approve user
        }
    }

    public void removeUser() {
        if(isAdmin()) {
            // logic to remove user
        }
    }

    public void verifySolution() {
        if(isAdmin() || isEditor()) {
            // logic to verify solution
        }
    }

}

