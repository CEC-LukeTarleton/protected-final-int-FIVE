package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

public class QuestionApplication {
    // Private attributes
    private QuestionList questionList;
    private UserList userList;
    private User currentUser;
    private Question currentQuestion;

    // Constructor
    public QuestionApplication() {
    }

    // Question search methods
    public ArrayList<Question> findQuestionByTitle(String title) {
        return null;
    }

    public ArrayList<Question> findQuestionByCategory(String category) {
        return null;
    }

    public ArrayList<Question> findQuestionByDifficulty(Difficulty difficulty) {
        return null;
    }

    public ArrayList<Question> findQuestionByLanguage(String language) {
        return null;
    }

    // Account methods
    public User mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
        UserList userList = UserList.getInstance();
        User newUser = new User(username, password, email, USCID, DOB, Roles.USER);
        userList.addUser(newUser);
        return newUser;
        DataWriter dataWriter = new DataWriter();
        dataWriter.saveUsers();
    }

    public User loginAccount(String username, String password) {
        UserList userList = UserList.getInstance();
        for (User user : userList.getInstance().getAllUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                this.currentUser = user;
                return user;
            }
        }
        return null;
    }

    public User loginAccount(UUID id, String password) {
        UserList userList = UserList.getInstance();
        for (User user : userList.getInstance().getAllUsers()) {
            if (user.getId().equals(id) && user.getPassword().equals(password)) {
                this.currentUser = user;
                return user;
            }
        }
        return null;
    }

    public boolean logout() {
        DataWriter dataWriter = new DataWriter();
        
        if (currentUser != null) {
            currentUser = null;
            dataWriter.saveUsers();
            dataWriter.saveQuestions();
            return true;
        }
        
        return false;
    }

    // Favorite question methods
    public void favoriteQuestion() {
    }

    public void removeFavoriteQuestion() {
    }

    public void viewFavoriteQuestion(Question quest) {
    }

    public Question getPreviousQuestion() {
        return null;
    }

    public ArrayList<Question> getAllQuestions() {
        return null;
    }

    // Question management
    public void addQuestion() {
    }

    public void editQuestion(Question quest) {
    }

    public void removeQuestion(Question quest) {
    }

    public void commentQuestion() {
    }

    // Solution management
    public Solution findSolution() {
        return null;
    }

    public Solution findSolution(String language) {
        return null;
    }

    public Solution findSolution(String difficulty) {
        return null;
    }

    public Solution findSolutionByCompany(String company) {
        return null;
    }

    public Solution findSolutionByCourse(String course) {
        return null;
    }

    public void addSolution() {
    }

    public void removeSolution(Solution solution) {
    }

    public void editSolution(Solution solution) {
    }

    public void commentSolution() {
    }

    // Comment management
    public void addComment() {
    }

    public void removeComment(Comment comment) {
    }

    public void editComment(Comment comment) {
    }

    // Admin/verification
    public void approveUser() {
    }

    public void removeUser() {
    }

    public void verifySolution() {
    }
}
