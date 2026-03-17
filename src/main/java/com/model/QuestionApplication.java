package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

//************** were gonna have to redo this class; the questionApp is just the facade--it can't have logic, ill just redo the logins for now
public class QuestionApplication {
    // Private attributes
    private QuestionList questionList;
    private UserList userList;
    private User currentUser;
    private Question currentQuestion;

    // Constructor
    public QuestionApplication() {
        this.questionList = QuestionList.getInstance();
        this.userList = UserList.getInstance();
        this.currentUser = null;
        this.currentQuestion = null;
    }

    // Question search methods
    public ArrayList<Question> findQuestionByTitle(String title) {
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> questions = questionList.getQuestions();
        for (Question question : questions) {
            if (question.getTitle().equalsIgnoreCase(title)) {
                allQuestions.add(question);
            }
        }
        return allQuestions;
    }

    public ArrayList<Question> findQuestionByCategory(Category category) {
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> questions = questionList.getQuestions();
        for (Question question : questions) {
            if (question.getCategory().equals(category)) {
                allQuestions.add(question);
            }
        }
        return allQuestions;
    }

    public ArrayList<Question> findQuestionByDifficulty(Difficulty difficulty) {
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> questions = questionList.getQuestions();
        for (Question question : questions) {
            if (question.getDifficulty().equals(difficulty)) {
                allQuestions.add(question);
            }
        }
        return allQuestions;
    }

    public ArrayList<Question> findQuestionByLanguage(Language language) {
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> questions = questionList.getQuestions();
        for (Question question : questions) {
            if (question.getLanguage().equals(language)) {
                allQuestions.add(question);
            }
        }
        return allQuestions;
    }

    // Account methods
    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
        User user = new User(username, password, email, USCID, DOB, Roles.USER);
        user.mkAccount(username, password, DOB, email, USCID);
    }

    public void mkAccount(String username, String password, LocalDate DOB, String email) {
        User user = new User(username, password, email, null, DOB, Roles.USER);
        user.mkAccount(username, password, DOB, email);
    }

    public User loginAccount(String username, String password) {
        User user = UserList.getInstance().getUser(username, password);
        
        
        if (user != null) {
            this.currentUser = user;
            return this.currentUser;
        }
        return null;
    }

    public User loginAccount(UUID id, String password) {
        UserList userList = UserList.getInstance();
        for (User user : userList.getInstance().getAllUsers()) {
            if (user.getGenUUID().equals(id) && user.getPassword().equals(password)) {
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
        return QuestionList.getInstance().getAllQuestions();
    }

    // Question management
    public void addQuestion() {
    }

    public void editQuestion(Question quest) {
    }

    public void removeQuestion(Question quest) {
        QuestionList.getInstance().removeQuestion(quest);
    }

    public void commentQuestion() {
    }

    // Solution management
    public Solution findSolution() {
        return null;
    }

    public Solution findSolutionByLanguage(String language) {
        return QuestionList.getInstance().findSolutionByLanguage(language);
    }

    public Solution findSolutionByDifficulty(Difficulty difficulty) {
        return QuestionList.getInstance().findSolutionByDifficulty(difficulty);
    }

    public Solution findSolutionByCompany(String company) {
        return QuestionList.getInstance().findSolutionByCompany(company);
    }

    public Solution findSolutionByCourse(String course) {
        return QuestionList.getInstance().findSolutionByCourse(course);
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
