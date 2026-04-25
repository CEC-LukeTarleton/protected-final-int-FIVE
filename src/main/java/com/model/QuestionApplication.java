package com.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class QuestionApplication {

    // Private attributes
    private QuestionList questionList;
    private Question currentQuestion;
    private UserList userList;
    private User currentUser;
    private DailyChallenge dailyChallenge;
    private ArrayList<Question> searchResults;
    private static QuestionApplication questionApp;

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
    public boolean mkAccount(String username, String password, LocalDate DOB, String email, String USCID, Roles role) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email, USCID, role); //call userlist mk account method if account is made with USCID
        return true;
    }

    public static QuestionApplication getInstance() {
        if (questionApp == null) {
            questionApp = new QuestionApplication();
        }
        return questionApp;
    }

    /**
     * Overloaded mkAccount method for non usc students.
     *
     * @param username
     * @param password
     * @param DOB
     * @param email
     */
    public boolean mkAccount(String username, String password, LocalDate DOB, String email, Roles role) {
        UserList.getInstance().mkAccount(null, username, password, DOB, email, role); //call userlist mk account method if account is made without USCID
        return true;
    }

    /**
     * calls the Login method in backend. Returns User.
     *
     * @param username
     * @param password
     * @return User
     */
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

    public User getCurrentUser() {
        return this.currentUser;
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

        if (searchResults == null || index < 1 || index > searchResults.size()) { //while this doesnt matter rn since its hardcoded, this will help in the future with user input.
            System.out.println("Invalid selection.");
            return null;
        }

        Question selected = searchResults.get(index - 1); //index - 1 becuase arraylist begins at 0 
        return viewQuestion(selected);
    }

    /**
     * Selects a question from the full list of questions based on the provided
     * index
     *
     * @param index
     * @return question that the user selected to view, or null if the selection
     * is invalid
     */
    public Question selectQuestion(int index) {
        if (index < 1 || index > questionList.getQuestionList().size()) {
            System.out.println("Invalid selection.");
            return null;

        }

        return questionList.getQuestionList().get(index - 1);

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
     * maybe too much logic?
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

        if (currentUser != null) {
            currentUser.setLastViewedQuestion(question); // set the last viewed question for the user
            currentUser.incrementQuestionsViewed();
            DataWriter.saveUsers(); // save viewed question.

        }

        this.currentQuestion = question;
        question.displayFull();
        return question;

    }

    public Question getCurrentQuestion() {
        return this.currentQuestion;
    }

    public void displayAllQuestions() {
        QuestionList.getInstance().displayAllQuestions();
    }

    public Question addQuestion(User user,
            String title,
            String description,
            Category category,
            Language language,
            Difficulty difficulty,
            GoalTime goalTime,
            boolean validCompany,
            String source,
            Course course,
            ArrayList<Section> sections) {
        return QuestionList.getInstance().addQuestion(user, title, description, category, language, difficulty, goalTime, true, source, course, sections);
    }

    public void editQuestion(Question quest) {
        if (QuestionList.getInstance().editQuestion(quest, currentUser) == true) {
            DataWriter.saveQuestions();
        }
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
    public ArrayList<Solution> displayAllSolutions(Question question) {

        return QuestionList.getInstance().displayAllSolutions(question);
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
    public void addSolution(Question currQuestion, String username, String title, String content, Language language, Difficulty difficulty, String image,
            ArrayList<Section> sections) {
        if (currQuestion == null) { //curr question cant be null
            System.out.println("No question selected to add a solution to.");
            return;
        }

        Solution solution;

        if (image != null) { //if image is not null, create solution with image, call other constructor that doesnt use image
            solution = new Solution(username, title, content, language, difficulty, image, 0, sections); //rating will always be 0, since its JUST being made.
        } else {
            solution = new Solution(username, title, content, language, difficulty, 0, sections);
        }
        currQuestion.getSolutions().add(solution);

        if (currentUser != null) {
            currentUser.incrementSolutionsAdded(); //increment the number of solutions added by the user
            DataWriter.saveUsers();
        }

        DataWriter.saveQuestions();

    }

    public void addSolution(Question currQuestion, String username, String title, String content, Language language, Difficulty difficulty,
            ArrayList<Section> sections) {
        addSolution(currQuestion, username, title, content, language, difficulty, null, sections); //call the other add solution method with image as null
        //helps with simplicity.
    }

    /**
     * Removes a solution from the current question.
     *
     * @param solution
     */
    public void removeSolution(Question currQuestion, Solution solution) {
        if (currQuestion == null) {
            System.out.println("No question selected.");
            return;
        }
        if (solution == null) {
            System.out.println("No solution selected.");
            return;
        }
        if (currentUser == null) {
            System.out.println("Create an account or log in to remove a solution.");
            return;
        }
        if (!solution.getUsername().equalsIgnoreCase(currentUser.getUsername()) && !currentUser.isAdmin()) {
            System.out.println("Only the author or an admin can remove this solution.");
            return;
        }
        currQuestion.removeSolution(solution);
        DataWriter.saveQuestions();
        System.out.println("Solution removed successfully.");
    }

    /**
     * Edits an existing solution.
     *
     * @param solution
     */
    public void editSolution(Question solution) {
        if (solution == null) {
            System.out.println("No solution selected to edit.");
            return;
        }
        QuestionList.getInstance().editQuestion(solution, currentUser);
        DataWriter.saveQuestions();
    }

    /**
     * Allows the user to comment on a solution. The user must be logged in to
     * comment on a solution.
     */
    public void commentOnSolution() {
        if (currentUser == null) {
            System.out.println("Create an account or log in to comment on solutions.");
            return;
        }

        //should comment on Solution get the index of the solution so it knows what to point to?
        QuestionList.getInstance().commentOnSolution("pls help", currentUser);
    }

    // Comment management
    public void addComment(Question currQuestion, String username, String content, Double rating) {
        if (currQuestion == null) { //curr question cant be null
            System.out.println("No question selected to comment on.");
            return;
        }
        Comment comment = new Comment(username, content, rating);
        currQuestion.addComment(comment);
        DataWriter.saveQuestions();

    }

    /**
     * Removes a comment from the current question. Only the author of the
     * comment or an admin can remove a comment.
     *
     * @param comment
     */
    public void removeComment(Question comment) {
        QuestionList.getInstance().removeComment(comment, currentUser);
    }

    /**
     * Edits an existing comment. Only the author of the comment can edit it.
     *
     * @param comment
     */
    public void editComment(Question comment) {
        if (currentUser == null || currentUser.getUsername() != comment.getUsername()) {
            System.out.println("Only the author of the comment can edit it.");
            return;
        }
        QuestionList.getInstance().editComment(comment, currentUser);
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
     * Gets the current daily streak from the user
     *
     * @return The current streak count
     */
    public int getStreakCount() {
        if (currentUser != null) {
            return currentUser.getStreak();
        }
        return 0;
    }

    /**
     * Completes the daily task for the current user Increments the streak by
     * one and upates to user.json
     */
    public void completeDailyTask() {
        if (currentUser != null) {
            currentUser.incrementStreak();
            DataWriter.saveUsers();
            System.out.println("Great Coding! Your daily streak is now: " + currentUser.getStreak());
        }
    }

}
