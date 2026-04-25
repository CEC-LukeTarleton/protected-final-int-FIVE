package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * The User class represents a user of the question application.
 */
public class User {

    // Attributes
    private String username;
    private String password;
    private String email;
    private String USCID;
    private ArrayList<Question> favoriteQuestion;
    private Roles Roles;
    protected UUID id;
    private LocalDate DOB;
    private int streak;
    private int questionsViewed;
    private int solutionsAdded;
    private Question lastViewedQuestion; //store the question that the user last viewed, for the "jump back in" feature.

    /**
     * If the user already has a UUID, read in that UUID. else, generate a new
     * UUID for the user.
     *
     * @param id
     * @param username
     * @param password
     * @param email
     * @param USCID
     * @param DOB
     * @param Roles
     */
    public User(UUID id, String username, String password, String email, String USCID, LocalDate DOB, Roles Roles, int streak, int questionsViewed,
            int solutionsAdded
    ) {

        if (id == null) {
            this.id = UUID.randomUUID(); //generate a new UUID if the user doesn't have one already.
        } else {
            this.id = id; //read in the UUID already assigned with this user.
        }

        this.username = username;
        this.password = password;
        this.email = email;
        this.USCID = USCID;
        this.DOB = DOB;
        this.Roles = Roles;
        this.favoriteQuestion = new ArrayList<>();
        this.streak = streak;
        this.questionsViewed = questionsViewed;
        this.solutionsAdded = solutionsAdded;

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
    public User(UUID id, String username, String password, String email, LocalDate DOB, Roles Roles, int streak, int questionsViewed,
            int solutionsAdded
    ) {

        if (id == null) {
            this.id = UUID.randomUUID(); //generate a new UUID if the user doesn't have one already.
        } else {
            this.id = id; //read in the UUID already assigned with this user.
        }

        this.username = username;
        this.password = password;
        this.email = email;
        this.DOB = DOB;
        this.Roles = Roles;
        this.favoriteQuestion = new ArrayList<>();
        this.streak = streak;
        this.questionsViewed = questionsViewed;
        this.solutionsAdded = solutionsAdded;
    }

    /**
     * A constructor for an empty user (Initialization)
     */
    public User() {
        this.id = null;
        this.username = "";
        this.password = "";
        this.email = "";
        this.DOB = null;
        this.Roles = null;
        this.favoriteQuestion = null;
    }
    //^^ idk if we need this lowkey, i would imagine a user can't create an account/exist if they dont have a username, password, etc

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
     * @return the User object if the email and password match, null otherwise
     */
    public User loginAccountByEmail(String email, String password) {
        return UserList.getInstance().getUser(email, password);
    }

    /**
     * Allows a user to log in using their USCID and password.
     *
     * @param USCID the USC ID of the user
     * @param password the password of the user
     * @return true if the USCID and password match, false otherwise
     */
    public User loginAccountByUSCID(String USCID, String password) {
        return UserList.getInstance().getUser(USCID, password);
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

    /**
     * returns the last viewed question in the frontend
     *
     * @return last viewed question.
     */
    public Question getLastViewedQuestion() {
        return this.lastViewedQuestion;
    }

    public void setLastViewedQuestion(Question question) {
        this.lastViewedQuestion = question;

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

    /**
     * Returns the list of favorite questions that user has marked as favorite.
     * This method allows users to view their collection of favorite questions.
     *
     * @return the list of favorite questions
     */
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
    /**
     * Checks if the user is an administrator.
     *
     * @return true if the user is an administrator, false otherwise
     */
    public boolean isAdmin() {
        return this.Roles == Roles.ADMIN;
    }

    /**
     * Checks if the user is an editor.
     *
     * @return true if the user is an editor, false otherwise
     */
    public boolean isEditor() {
        return this.Roles == Roles.EDITOR;
    }

    /**
     * Attempts to approve a user by upgrading their role. Onlu non-admin users
     * can be approved, and only if the target user currently has the STUDENT
     * role.
     *
     * @param user the user to be approved, ignored if null or if user is an
     * admin
     */
    public void approveUser(User user) {
        if (isAdmin() || user == null) {
            return;
        }
        if (user.getRole() == Roles.STUDENT) {
            user.Roles = Roles.USER;
        }
    }

    /**
     * Removes a user from the system. Only administrators are allowed to remove
     * users.
     *
     * @param toRemove the user to remove
     */
    public void removeUser(User toRemove) {
        if (isAdmin()) {
            UserList.getInstance().removeUser(toRemove);
        }
    }

    //streak stuff
    public void incrementStreak() {
        this.streak++;
    }

    public int getStreak() {
        return streak;
    }

    /**
     * question viewed stuff
     */
    public int getQuestionsViewed() {
        return questionsViewed;
    }

    public void incrementQuestionsViewed() {
        this.questionsViewed++;
    }

    public int getSolutionsAdded() {
        return solutionsAdded;
    }

    public void incrementSolutionsAdded() {
        this.solutionsAdded++;
    }

}
