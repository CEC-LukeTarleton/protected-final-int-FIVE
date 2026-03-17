package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

// Hello
public class User {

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
     *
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
     * A user may not be a USC student, so overload a constructor that accounts
     * for that.
     *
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
    /**
     * Allows a user to log in using their username and password.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @return the User object if the username and password match, null
     * otherwise
     */
    public User loginAccount(String username, String password) {
        return UserList.getInstance().getUser(username, password);
    }

    /**
     * Allows a user to log in using their email and password.
     *
     * @param email the email of the user
     * @param password the password of the user
     * @return true if the email and password match, false otherwise
     */
    public boolean loginAccountByEmail(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    /**
     * Allows a user to log in using their USCID and password.
     *
     * @param USCID the USC ID of the user
     * @param password the password of the user
     * @return true if the USCID and password match, false otherwise
     */
    public boolean loginAccountByUSCID(String USCID, String password) {
        return this.USCID.equals(USCID) && this.password.equals(password);
    }

    /**
     * Creates a new account for the user with the provided information.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @param DOB the date of birth of the user
     * @param email the email of the user
     * @param USCID the USC ID of the user
     */
    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;

        UserList userList = UserList.getInstance();
        User newUser = new User(username, password, email, USCID, DOB, Roles.USER);
        userList.addUser(newUser);
        DataWriter.saveUsers();
    }

    /**
     * Overloaded mkAccount method for users who are not USC students.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @param DOB the date of birth of the user
     * @param email the email of the user
     */
    public void mkAccount(String username, String password, LocalDate DOB, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = null;

        UserList userList = UserList.getInstance();
        User newUser = new User(username, password, email, USCID, DOB, Roles.USER);
        userList.addUser(newUser);
        DataWriter.saveUsers();
    }

    /**
     * Checks if the provided username or email and password match the user's
     * credentials.
     *
     * @param nameOrEmail the username or email of the user
     * @param password the password of the user
     * @return true if the credentials match, false otherwise
     */
    public boolean isMatch(String nameOrEmail, String password) {
        // case sensitivity
        boolean isMatch = this.username.equalsIgnoreCase(nameOrEmail) || this.email.equalsIgnoreCase(nameOrEmail);
        boolean isPasswordMatch = this.password.equals(password);
        return isMatch && isPasswordMatch;
    }

    /**
     * Checks if the provided UUID and password match the user's credentials.
     *
     * @param id the UUID of the user
     * @param password the password of the user
     * @return true if the credentials match, false otherwise
     */
    public boolean isMatch(UUID id, String password) {
        // case sensitivity
        boolean isMatch = this.id.equals(id);
        boolean isPasswordMatch = this.password.equals(password);
        return isMatch && isPasswordMatch;
    }

    public boolean logout() {
        return true;
    }

    // Getters
    /**
     * Returns the username of the user.
     *
     * @return the username of the user
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the email of the user.
     *
     * @return the email of the user
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the password of the user.
     *
     * @return the password of the user
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the USCID of the user.
     *
     * @return the USCID of the user
     */
    public String getUSCID() {
        return USCID;
    }

    /**
     * Returns the UUID of the user.
     *
     * @return the UUID of the user
     */
    public UUID getGenUUID() {
        return id;
    }

    /**
     * Returns the date of birth of the user.
     *
     * @return the date of birth of the user
     */
    public LocalDate getDOB() {
        return DOB;
    }

    /**
     * Returns the role of the user.
     *
     * @return the role of the user
     */
    public Roles getRole() {
        return Roles;
    }

    // Favorite Question Methods
    public void addFavoriteQuestion(Question question) {
        if (!favoriteQuestion.contains(question)) {
            favoriteQuestion.add(question);
        }
    }

    public void removeFavoriteQuestion(Question question) {
        favoriteQuestion.remove(question);
    }

    public ArrayList<Question> viewFavoriteQuestion(Question question) {
        ArrayList<Question> questions = new ArrayList<>();
        for (Question q : favoriteQuestion) {
            if (q.equals(question)) {
                questions.add(q);
            }
        }
        return questions;
    }

    public ArrayList<Question> getFavoriteQuestions() {
        return favoriteQuestion;
    }

    /**
     * Returns the question that appears immediately before the given question
     * in the user's viewing history.
     *
     * @param question
     * @return
     */
    public Question getPreviousQuestion(Question question) {
        int index = favoriteQuestion.indexOf(question);
        if (index > 0) {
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

    public void approveUser(User user) {
        if (isAdmin() || user == null) {
            return;
        }
        if (user.getRole() == Roles.STUDENT) {
            user.Roles = Roles.USER;
        }
    }

    public void removeUser(User toRemove) {
        if (isAdmin()) {
            UserList.getInstance().removeUser(toRemove);
        }
    }

    public void verifySolution(Question question) {
        if (isAdmin() || isEditor()) {
            // code to verify solution
        }
    }

}
