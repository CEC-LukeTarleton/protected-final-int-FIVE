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
    private DailyChallenge dailyChallenge;

    // Constructor
    public QuestionApplication() {
        this.questionList = QuestionList.getInstance();
        this.userList = UserList.getInstance();
        this.currentUser = null;

    }

    // Account methods
    /**
     * mkAccount method for usc students.
     *
     * @param username
     * @param password
     * @param DOB
     * @param email
     * @param USCID
     */
    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email, USCID); //call userlist mk account method if account is made with USCID

    }

    /**
     * Overloaded mkAccount method for non usc students.
     *
     * @param username
     * @param password
     * @param DOB
     * @param email
     */
    public void mkAccount(String username, String password, LocalDate DOB, String email) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email); //call userlist mk account method if account is made without USCID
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
        for (User user : userList.getInstance().getUserList()) {
            if (user.getGenUUID().equals(id) && user.getPassword().equals(password)) {
                this.currentUser = user;
                return user;
            }
        }
        return null;
    }

    public boolean logout() {

        if (currentUser != null) {
            currentUser = null;
            DataWriter.saveUsers();
            DataWriter.saveQuestions();
            return true;
        }

        return false;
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

    public Question findQuestionByDifficulty(Difficulty difficulty) {
        return QuestionList.getInstance().findQuestionByDifficulty(difficulty);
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

    // Favorite question methods
    /**
     * Adds a question to the user's list of favorite questions. if it is not
     * already in the list of favorite questions.
     *
     * @param question the question to be added to the list of favorite
     * questions
     */
    public void addFavoriteQuestion(Question question) {
        ArrayList<Question> favoriteQuestion = currentUser.getFavoriteQuestions();
        if (question != null && !favoriteQuestion.contains(question)) {
            favoriteQuestion.add(question);
        }
    }

    /**
     * Removes a question from the user's list of favorite questions if it is in
     * the list.
     *
     * @param question the question to be removed from the list of favorite
     * questions
     */
    public void removeFavoriteQuestion(Question question) {
        ArrayList<Question> favoriteQuestion = currentUser.getFavoriteQuestions();
        if (favoriteQuestion.contains(question)) {
            favoriteQuestion.remove(question);
        }
    }

    /**
     * Allows the user to view their list of favorite questions. This method can
     * be used to display the user's favorite questions or to retrieve the list
     * for other reasons.
     *
     * @param question the question to be viewed.
     */
    public void viewFavoriteQuestion(Question question) {
        ArrayList<Question> favoriteQuestion = currentUser.getFavoriteQuestions();
        for (Question q : favoriteQuestion) {
            if (q.equals(question)) {
                System.out.println(q);
            }
        }
    }

    /**
     * Allows the user to view a specific question. This method can be used to
     *
     * @param question
     */
    public void viewQuestion(Question question) { //*******this needs to be done next in order to advance */
        //thinking that this method will set the current question in the UI to the question being viewed.
        //this will allow the user to then add sections, solutions, and comments to the question being viewed.
        //will the question to be viewed be hardcoded in?
    }

    public Question getPreviousQuestion() {
        return null;
    }

    public void displayAllQuestions() {
        QuestionList.getInstance().displayAllQuestions();
    }

    // Question management
    public Question addQuestion(String username,
            String title,
            String description,
            Category category,
            Language language,
            Difficulty difficulty,
            GoalTime goalTime,
            boolean validCompany,
            String source,
            Course course) {

        return QuestionList.getInstance().addQuestion(username, title, description, category, language, difficulty, goalTime, true, source, course);

    }

    public void editQuestion(Question quest) {
    }

    public void removeQuestion(Question quest) {
        QuestionList.getInstance().removeQuestion(quest);
    }

    public void commentQuestion() {
    }

    // Section management
    public void addSection(Question currQuestion, String sectionName, String content, String imgUrl) {
        if (currQuestion == null) { //curr question cant be null
            System.out.println("No question selected to add a section to.");
            return;
        }
        Section section = new Section(sectionName, content, imgUrl);
        currQuestion.addSection(section);
        DataWriter.saveQuestions();
    }

    // Solution management
    public Solution findSolution() {
        return null;
    }

    public Solution findSolutionByLanguage(Language language) {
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

    /**
     * Adds a solution to the current question. WITH IMAGE
     *
     * @param currQuestion
     * @param username
     * @param content
     * @param language
     * @param difficulty
     * @param image
     */
    public void addSolution(Question currQuestion, String username, String content, Language language, Difficulty difficulty, String image) {
        if (currQuestion == null) { //curr question cant be null
            System.out.println("No question selected to add a solution to.");
            return;
        }

        Solution solution;

        if (image != null) { //if image is not null, create solution with image, call other constructor that doesnt use image
            solution = new Solution(content, username, language, difficulty, image, 0); //rating will always be 0, since its JUST being made.
        } else {
            solution = new Solution(content, username, language, difficulty, 0);
        }
        currQuestion.addSolution(solution);
        DataWriter.saveQuestions();
    }

    public void addSolution(Question currQuestion, String username, String content, Language language, Difficulty difficulty) {
        addSolution(currQuestion, username, content, language, difficulty, null); //call the other add solution method with image as null
        //helps with simplicity.
    }

    public void removeSolution(Solution solution) {
    }

    public void editSolution(Solution solution) {
    }

    public void commentSolution() {
    }

    // Comment management
    public void addComment(Question currQuestion, String username, String content, double rating) {
        if (currQuestion == null) { //curr question cant be null
            System.out.println("No question selected to comment on.");
            return;
        }
        Comment comment = new Comment(username, content, rating);
        currQuestion.addComment(comment);
        DataWriter.saveQuestions();

    }

    public void removeComment(Comment comment) {
    }

    public void editComment(Comment comment) {
    }

    // Admin/verification
    public void approveUser() {
        if (currentUser != null && currentUser.getRole() == Roles.ADMIN) {
            // Logic to approve a user account
            return;
        } 
        else {
            System.out.println("Only admins can approve user accounts.");
        }
    }

    public void removeUser() {
        if (currentUser != null && currentUser.getRole() == Roles.ADMIN) {
            // Logic to remove a user account
            return;
        } 
        else {
            System.out.println("Only admins can remove user accounts.");
        }
    }
}
