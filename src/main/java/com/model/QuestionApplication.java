package com.model;

import java.time.LocalDate;
import java.util.ArrayList;

//************** were gonna have to redo this class; the questionApp is just the facade--it can't have logic, ill just redo the logins for now
public class QuestionApplication {

    // Private attributes
    private QuestionList questionList;
    private UserList userList;
    private User currentUser;
    private DailyChallenge dailyChallenge;
    private ArrayList<Question> searchResults;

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
    public void mkAccount(String username, String password, LocalDate DOB, String email, String USCID, Roles role) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email, USCID, role); //call userlist mk account method if account is made with USCID

    }

    /**
     * Overloaded mkAccount method for non usc students.
     *
     * @param username
     * @param password
     * @param DOB
     * @param email
     */
    public void mkAccount(String username, String password, LocalDate DOB, String email, Roles role) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email, role); //call userlist mk account method if account is made without USCID
    }

    public User loginAccount(String username, String password) {
        User user = UserList.getInstance().getUser(username, password); //if the username is actually an uscID or email, the get user method  will still work

        if (user != null) {
            this.currentUser = user;
            return this.currentUser;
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
        searchResults = QuestionList.getInstance().findQuestionByTitle(title);
        return searchResults;

    }

    public ArrayList<Question> findQuestionByCategory(Category category) {
        searchResults = QuestionList.getInstance().findQuestionByCategory(category);
        return searchResults;
    }

    public ArrayList<Question> findQuestionByDifficulty(Difficulty difficulty) {
        searchResults = QuestionList.getInstance().findQuestionByDifficulty(difficulty);
        return searchResults;
    }

    public ArrayList<Question> findQuestionByLanguage(Language language) {
        searchResults = QuestionList.getInstance().findQuestionByLanguage(language);
        return searchResults;
    }

    public ArrayList<Question> findQuestionByGoalTime(GoalTime goalTime) {
        searchResults = QuestionList.getInstance().findQuestionByGoalTime(goalTime);
        return searchResults;
    }

    public ArrayList<Question> findQuestionByCourse(Course course) {
        searchResults = QuestionList.getInstance().findQuestionByCourse(course);
        return searchResults;
    }

    /**
     * Allows the user to select a question from the last search results and
     * view its details
     *
     * @param index
     * @return the question that the user selected to view, or null if the
     * selection is invalid
     */
    public Question selectFromLastSearch(int index) {
        if (index < 1 || index > searchResults.size()) { //while this doesnt matter rn since its hardcoded, this will help in the future with user input.
            System.out.println("Invalid selection.");
            return null;
        }

        Question selected = searchResults.get(index - 1); //index - 1 becuase arraylist begins at 0 
        return viewQuestion(selected);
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
        if (currentUser == null) {
            System.out.println("Create an account or log in to add questions to favorites.");
            return;
        }

        ArrayList<Question> favorites = currentUser.getFavoriteQuestions();
        if (favorites.contains(question)) {
            System.out.println("Question \"" + question.getTitle() + "\" is already in favorites.");
            return;
        }

        currentUser.addFavoriteQuestion(question);
        System.out.println("Added \"" + question.getTitle() + "\" to favorites.");
        DataWriter.saveUsers(); // save after modification
    }

    /**
     * Removes a question from the user's list of favorite questions if it is in
     * the list.
     *
     * @param question the question to be removed from the list of favorite
     * questions
     */
    public void removeFavoriteQuestion(Question question) {
        if (currentUser == null) {
            System.out.println("Create an account or log in to add questions to favorites.");
            return;
        }

        ArrayList<Question> favorites = currentUser.getFavoriteQuestions();
        if (!favorites.contains(question)) {
            System.out.println("Question \"" + question.getTitle() + "\" is not in favorites.");
            return;
        }

        currentUser.removeFavoriteQuestion(question);
        System.out.println("Removed \"" + question.getTitle() + "\" from favorites.");
        DataWriter.saveUsers(); // save after modification
    }

    /**
     * Allows the user to view their list of favorite questions. This method can
     * be used to display the user's favorite questions or to retrieve the list
     * for other reasons.
     *
     * @param question the question to be viewed.
     */
    public void viewFavoriteQuestions() {
        if (currentUser == null) {
            System.out.println("No user is logged in.");
            return;
        }

        ArrayList<Question> favorites = currentUser.getFavoriteQuestions();
        if (favorites.isEmpty()) {
            System.out.println("You have no favorite questions.");
            return;
        }

        System.out.println("=== Your Favorite Questions ===");
        int index = 1;
        for (Question q : favorites) {
            System.out.println(index + ". " + q.getTitle() + " by " + q.getUsername());
            q.displaySummary(1); // show username + description neatly
            System.out.println("---------------------------");
            index++;
        }
    }

    /**
     * Allows the user to view a specific question. This method can be used to
     *
     * @param question
     */
    public Question viewQuestion(Question question) { //*******this needs to be done next in order to advance */
        //thinking that this method will set the current question in the UI to the question being viewed.
        //this will allow the user to then add sections, solutions, and comments to the question being viewed.
        //will the question to be viewed be hardcoded in?

        if (question == null) {
            System.out.println("Question not found.");
            return null;
        }

        question.displayFull();
        return question;

    }

    // public Question getPreviousQuestion() {
    //     return null;
    // }
    public void displayAllQuestions() {
        QuestionList.getInstance().displayAllQuestions();
    }

    // Question management
    public Question addQuestion(User user,
            String title,
            String description,
            Category category,
            Language language,
            Difficulty difficulty,
            GoalTime goalTime,
            boolean validCompany,
            String source,
            Course course) {

        return QuestionList.getInstance().addQuestion(user, title, description, category, language, difficulty, goalTime, true, source, course);

    }

    public void editQuestion(Question quest) {
        if(currentUser == null || currentUser.getUsername() != quest.getUsername()) {
            System.out.println("Only the author of the question can edit it.");
            return;
        }
            QuestionList.getInstance().editQuestion(quest);
            DataWriter.saveQuestions();
    }

    public void removeQuestion(Question quest, User user) {
        QuestionList.getInstance().removeQuestion(quest, user);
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

    /**
     * Removes a solution from the current question.
     * 
     * @param solution
     */
    public void removeSolution(Solution solution) {
        if (solution == null) {
            System.out.println("No solution selected to remove.");
            return;
        }
        QuestionList.getInstance().removeSolution(solution);
        DataWriter.saveQuestions();
    }

    /**
     * Edits an existing solution.
     *
     * @param solution
     */
    public void editSolution(Solution solution) {
        if (solution == null) {
            System.out.println("No solution selected to edit.");
            return;
        }
        DataWriter.saveQuestions();
    }

    /**
     * Allows the user to comment on a solution. The user must be logged in to comment on a solution.
     */
    public void commentSolution() {
        if (currentUser == null) {
            System.out.println("Create an account or log in to comment on solutions.");
            return;
        }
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

    /**
     * Removes a comment from the current question. Only the author of the comment or an admin can remove a comment.
     * @param comment
     */
    public void removeComment(Comment comment) {
        if(currentUser == null || (currentUser.getUsername() != comment.getUsername() && currentUser.getRole() != Roles.ADMIN)) {
            System.out.println("Only the author of the comment or an admin can remove it.");
            return;
        }
            QuestionList.getInstance().removeComment(comment);
            DataWriter.saveQuestions();
    }

    /**
     * Edits an existing comment. Only the author of the comment can edit it.
     * @param comment
     */
    public void editComment(Comment comment) {
        if(currentUser == null || currentUser.getUsername() != comment.getUsername()) {
            System.out.println("Only the author of the comment can edit it.");
            return;
        }
        QuestionList.getInstance().editComment(comment);
        DataWriter.saveQuestions();
    }

    // Admin/verification
    public void approveUser() {
        if (currentUser != null && currentUser.getRole() == Roles.ADMIN) {
            // Logic to approve a user account
            return;
        } else {
            System.out.println("Only admins can approve user accounts.");
        }
    }

    public void removeUser() {
        if (currentUser != null && currentUser.getRole() == Roles.ADMIN) {
            // Logic to remove a user account
            return;
        } else {
            System.out.println("Only admins can remove user accounts.");
        }

    }

    /**
     * Grabs the current daily streak from DailyChallenge
     * @return The current streak count
     */
    public int getStreakCount() {
        return DailyChallenge.getInstance().getStreak();
    }
}
