package com.model;

import java.util.ArrayList;

public class QuestionList {

    private static QuestionList instance;
    private ArrayList<Question> questionList;

    // Constructor
    private QuestionList() {
        questionList = DataLoader.getQuestions();
    }

    public ArrayList<Question> getQuestions() {
        return this.questionList;
    }

    /**
     * Returns the single & current instance of QuestionList.
     *
     * @return The instance of QuestionList.
     */
    public static QuestionList getInstance() {
        if (instance == null) {
            instance = new QuestionList(); //if instance is null, initialize witin questionlist constructor
        }
        return instance;
    }

    /**
     * Prints all questions in the QuestionList.
     */
    public void displayAllQuestions() {
        int index = 1;
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            question.displaySummary(index); //display summary of each question, with index 0 since we dont need an index here.
            index++;
        }

        System.out.println("======================================");

    }

    /**
     * Returns a list of all questions in the QuestionList.
     *
     * @return A complete list of all questions found within QuestionList.
     */
    public ArrayList<Question> getAllQuestions() {

        return questionList; //questlionList will have all the questions, so just return it.
    }

    public ArrayList<Question> getQuestionList() {
        return questionList;
    }

    /**
     * Adds a new question to the list. Before adding, it checks if a question
     * with the same ID already exists in the list.
     *
     * @param question The question to be added to the list.
     */
    public Question addQuestion(User user, String title,
            String description,
            Category category,
            Language language,
            Difficulty difficulty,
            GoalTime goalTime,
            boolean validCompany,
            String source,
            Course course,
            ArrayList<Section> sections) {
        //theres no questions at this current moment, so add without checking (highly unlikely but yk)
        if (user.isEditor() != true && user.isAdmin() != true) { //check if the user is a editor or admin, if not they cant add questions
            System.out.println("Only editors and admins can add questions; Create an editor account to begin publishing questions!");
            return null;
        }

        if (QuestionList.getInstance().getAllQuestions().isEmpty()) {
            Question question = new Question(user.getUsername(), title, description, category, language, goalTime, difficulty, source, validCompany, course, null, sections);
            QuestionList.getInstance().getQuestionList().add(question);
            System.out.println("Question added successfully: " + title);
            DataWriter.saveQuestions();
            return question;
        }

        for (Question ques : QuestionList.getInstance().getQuestionList()) {
            if (ques.title.equalsIgnoreCase(title)) {
                System.out.println("Question with the same title already exists: " + title);
                return null;
            }
        }
        // If no duplicate title is found, add the question to the list
        Question question = new Question(user.getUsername(), title, description, category, language, goalTime, difficulty, source, validCompany, course, null, sections);
        QuestionList.getInstance().getQuestionList().add(question);
        System.out.println("Question added successfully: " + title);
        DataWriter.saveQuestions();
        return question;
    }

    /**
     * Removes a question from the list based on its ID. If a question with the
     * specified ID is found, it will be removed from the list.
     
     * @param question The question to be removed from the list.
     * @param user The User attempting to remove question from the list.
     */
    public void removeQuestion(Question question, User user) {
        if (!question.username.equalsIgnoreCase(user.getUsername()) && user.isAdmin() != true ) { //check if the questions username matches the users username, or check if user is admin
            System.out.println("Only admins and the creator of this question can remove this question.");
            return;
        }
        for (Question q : QuestionList.getInstance().getQuestions()) {
            if (q.getID().equals(question.getID())) {
                QuestionList.getInstance().getQuestionList().remove(q);
                return;
            }
        }
    }


    /**
     * Edits an existing question within the Question List.
     * @param updatedQuestion The question that is to be changed.
     * @param user The user that is trying to call the function; must match that of the creator.
     * @return Bool if it was passed successfully or not; True if done, False if denied. 
     */
    public boolean editQuestion(Question updatedQuestion, User user) {
        if (!updatedQuestion.username.equalsIgnoreCase(user.getUsername()) && user.isAdmin() != true || user == null) { //check if the questions username matches the users username, or check if user is admin

            System.out.println("Only admins and the creator of this question can remove this question.");
            return false;
        }

        //need to do this properly, this doesnt correctly rn (at least how i would expect an edit question method to.)
        for (int i = 0; i < questionList.size(); i++) {
            if (questionList.get(i).getID().equals(updatedQuestion.getID())) { //find the EXACT question

                questionList.set(i, updatedQuestion); //update the question with the new question

                return true;
            }
        }
        return false;
    }

    /**
     * Removes a comment from the questions.
     * @param comment The comment to remove.
     * @param user The user attempting to remove the comment.
     */
    public void removeComment(Comment comment, User user) {
        if (comment.getUsername().equals(user.getUsername()) || user.isAdmin()) {
            for (Question q : questionList) {
                q.getComments().remove(comment);
            }
            DataWriter.saveQuestions();
        }
    }

    /**
     * Edits a comment (approves it).
     * @param comment The comment to edit.
     * @param user The user attempting to edit the comment.
     */
    public void editComment(Comment comment, User user) {
        if (comment.getUsername().equals(user.getUsername()) || user.isAdmin()) {
            comment.approveComment = true;
            DataWriter.saveQuestions();
        }
    }

    /**
     * Finds all questions by a specific title.
     *
     * @param title The title of the question to find.
     * @return The list of questions with that title.
     */
    public ArrayList<Question> findQuestionByTitle(String title) {
        int index = 1;
        ArrayList<Question> questionsByTitle = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getTitle().contains(title)) {
                questionsByTitle.add(question); //if you find a question with that title ANYWHERE in it, add to the list of questions w that title
            }
        }

        if (questionsByTitle.isEmpty()) {
            System.out.println("No questions found with title: " + title);
        } else {

            System.out.println("Questions found with title " + title + ":");
            for (Question q : questionsByTitle) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByTitle;
        }

        return questionsByTitle;
    }
    
    public Question findQuestion(Question question) {
        for (Question q : QuestionList.getInstance().getQuestionList()) {
            if (q.getID().equals(question.getID())) {
                return q;
            }
        }
        return null;
    }

    /**
     * Finds a single question by its UUID ID. It iterates through all questions
     * in the list
     *
     * @param id
     * @return question object.
     */
    public Question findQuestionByUUID(Question q) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getID().equals(q.getID())) {
                return question;
            }
        }
        return null;

    }
    // Ensure that titles cannot match when making a question. 

    public ArrayList<Question> findQuestionByCategory(Category category) {
        int index = 1;
        ArrayList<Question> questionsByCategory = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getCategory() == category) {
                questionsByCategory.add(question); //if you find a question with that category, add to list
            }
        }

        if (questionsByCategory.isEmpty()) {
            System.out.println("No questions found with category: " + category.name());
        } else {

            System.out.println("Questions found with category " + category.name() + ":");
            for (Question q : questionsByCategory) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByCategory;
        }

        return questionsByCategory;
    }

    /**
     * Finds a question by its programming language. It iterates through all
     * questions in the QuestionList and checks if the language of each question
     * matches the specified language.
     *
     * @param language The programming language to search for in the questions.
     * @return The first question found that matches the specified language, or
     * null if nonexistent.
     */
    public ArrayList<Question> findQuestionByLanguage(Language language) {
        int index = 1;
        ArrayList<Question> questionsByLanguage = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getLanguage() == language) {
                questionsByLanguage.add(question); //if you find a question with that category, add to list
            }
        }

        if (questionsByLanguage.isEmpty()) {
            System.out.println("No questions found with language: " + language.name());
        } else {

            System.out.println("Questions found with language " + language.name() + ":");
            for (Question q : questionsByLanguage) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByLanguage;
        }

        return questionsByLanguage;
    }

    /**
     * Finds a question by its goal time. It iterates through all questions in
     * the QuestionList and checks if the goal time of each question matches the
     * specified goal time.
     *
     * @param goalTime The goal time to search for in the questions.
     * @return The first question found that matches the specified goal time, or
     * null if nonexistent.
     */
    public ArrayList<Question> findQuestionByGoalTime(GoalTime goalTime) {
        int index = 1;
        ArrayList<Question> questionsByGoalTime = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getGoalTime() == goalTime) {
                questionsByGoalTime.add(question); //if you find a question with that category, add to list
            }
        }

        if (questionsByGoalTime.isEmpty()) {
            System.out.println("No questions found with goal time: " + goalTime.name());
        } else {

            System.out.println("Questions found with goal time " + goalTime.name() + ":");
            for (Question q : questionsByGoalTime) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByGoalTime;
        }

        return questionsByGoalTime;
    }

    /**
     * Finds a question by its difficulty. It iterates through all questions in
     * the QuestionList and checks if the difficulty of each question matches
     * the specified difficulty.
     *
     * @param difficulty The difficulty level to search for in the questions.
     * @return The first question found that matches the specified difficulty,
     * or null if nonexistent.
     */
    public ArrayList<Question> findQuestionByDifficulty(Difficulty difficulty) {
        int index = 1;
        ArrayList<Question> questionsByDifficulty = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getDifficulty() == difficulty) {
                questionsByDifficulty.add(question); //if you find a question with that category, add to list
            }
        }

        if (questionsByDifficulty.isEmpty()) {
            System.out.println("No questions found with difficulty: " + difficulty.name());
        } else {

            System.out.println("Questions found with difficulty " + difficulty.name() + ":");
            for (Question q : questionsByDifficulty) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByDifficulty;
        }

        return questionsByDifficulty;
    }

    /**
     * Finds a question by its source. It iterates through all questions in the
     * QuestionList and checks if the source of each question matches the
     * specified source.
     *
     * @param source The source to search for in the questions.
     * @return The first question found that matches the specified source, or
     * null if nonexistent.
     */
    public Question findQuestionBySource(String source) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getSource().equals(source)) {
                return question;
            }
        }
        return null;
    }

    /**
     * Finds a question by its associated course. It iterates through all
     * questions in the QuestionList and checks if the course of each question
     * matches the specified course.
     *
     * @param course The course to search for in the questions.
     * @return The first question found that matches the specified course, or
     * null if nonexistent.
     */
    public ArrayList<Question> findQuestionByCourse(Course course) {
        int index = 1;

        ArrayList<Question> questionsByCourse = new ArrayList<>();
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getCourse() == course) {
                questionsByCourse.add(question); //if you find a question with that category, add to list
            }
        }

        if (questionsByCourse.isEmpty()) {
            System.out.println("No questions found with course: " + course.name());
        } else {

            System.out.println("Questions found with course " + course.name() + ":");
            for (Question q : questionsByCourse) {
                q.displaySummary(index);
                index++;
            }
            System.out.println("======================================");
            return questionsByCourse;
        }

        return questionsByCourse;

    }

    public ArrayList<Question> filterQuestion(ArrayList<Question> questions,
            String title,
            Category category,
            Language language,
            Difficulty difficulty) {
        return null;
    }

    public String sortTitle(ArrayList<Question> questions) {
        for (Question question : questions) {
            int n = question.getTitle().length();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    // Compare titles of two adjacent question objects
                    if (questions.get(j).getTitle().compareToIgnoreCase(questions.get(j + 1).getTitle()) > 0) {
                        // Swap question objects in the arraylist
                        Question temp = questions.get(j);
                        questions.set(j, questions.get(j + 1));
                        questions.set(j + 1, temp);
                    }
                }
            }
        }
        return questions.toString();
    }

    public String sortCourse(ArrayList<Question> questions) {
        for (Question question : questions) {
            int n = questions.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    // Compare courses of two adjacent question objects
                    if (questions.get(j).getCourse().compareTo(questions.get(j + 1).getCourse()) > 0) {
                        // Swap question objects in the arraylist
                        Question temp = questions.get(j);
                        questions.set(j, questions.get(j + 1));
                        questions.set(j + 1, temp);
                    }
                }
            }
        }
        return questions.toString();
    }

    /**
     * Sorts the questions list by programming language
     *
     * @param questions The list of questions to sort
     * @return The language of the first question in the sorted list
     */
    public Language sortLang(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getLanguage().compareTo(questions.get(j + 1).getLanguage()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);

                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getLanguage();
    }

    /**
     * Sorts the question list by GoalTime
     *
     * @param questions The list of questions to sort
     * @return The goal time of the first question in the sorted list
     */
    public GoalTime sortTime(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getGoalTime().compareTo(questions.get(j + 1).getGoalTime()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);
                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getGoalTime();
    }

    /**
     * Sorts the questions list by difficulty level
     *
     * @param questions The list of questions to be sorted
     * @return
     */
    public Difficulty sortDiffculty(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getDifficulty().compareTo(questions.get(j + 1).getDifficulty()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);
                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getDifficulty();
    }

    /**
     * Finds a solution by its content. It iterates through all questions and
     * their associated solutions, checking if the solution's content matches
     * the specified content.
     *
     * @param content The content to search for in the solutions.
     * @return The first solution found that matches the specified content, or
     * null if no such
     */
    public Solution findSolutionByContent(String content) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getContent().equals(content)) {
                    return solution;
                }
            }
        }
        return null;
    }

    

    /**
     * Finds a solution by its username. It iterates through all questions and
     * their associated solutions, checking if the solution's username matches
     * the specified username.
     *
     * @param username The username to search for in the solutions.
     * @return The first solution found that matches the specified username, or
     * null if no such solution exists.
     */
    public Solution findSolutionByUsername(String username) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getUsername().equals(username)) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * Finds a solution by its rating. It iterates through all questions and
     * their associated solutions, checking if the solution's rating matches the
     * specified rating.
     *
     * @param rating The rating to search for in the solutions.
     * @return The first solution found that matches the specified rating, or
     * null if no such solution exists.
     */
    public Solution findSolutionByRating(double rating) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getRating() == rating) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * Finds a solution by its associated question. It iterates through all
     * questions and their associated solutions, checking if the solution
     * belongs to the specified question.
     *
     * @param question The question to search for in the solutions.
     * @return The first solution found that is associated with the specified
     * question, or null if no such solution exists.
     */
    public Solution findSolutionByLanguage(Language language) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getLanguage().equals(language)) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * Finds a solution by difficulty. It iterates through all questions and
     * their associated solutions, checking if the solution's difficulty matches
     * the specified difficulty.
     *
     * @param difficulty The difficulty level to search for in the solutions.
     * @return The first solution found that matches the specified difficulty,
     * or null if no such solution exists.
     */
    public Solution findSolutionByDifficulty(Difficulty difficulty) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getDifficulty().equals(difficulty)) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * Finds a solution by company name. It iterates through all questions and
     * their associated solutions, checking if the solution's content contains
     * the specified company name.
     *
     * @param company The company name to search for in the solutions.
     * @return The first solution found that contains the specified company
     * name, or null if no such solution exists.
     */
    public Solution findSolutionByCompany(String company) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getContent().contains(company)) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * Finds a solution by course name. It iterates through all questions and
     * their associated solutions, checking if the solution's content contains
     * the specified course name.
     *
     * @param course The course name to search for in the solutions.
     * @return The first solution found that contains the specified course name,
     * or null if no
     */
    public Solution findSolutionByCourse(String course) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            for (Solution solution : question.getSolutions()) {
                if (solution.getContent().contains(course)) {
                    return solution;
                }
            }
        }
        return null;
    }

    /**
     * The ability to comment on a selected solution.
     * @param content The text that will be said within the comment.
     */
    public void commentOnSolution(String content, User user) {
        
    }

    public ArrayList<Solution> displayAllSolutions(Question question) {
        ArrayList<Solution> solutions = question.getSolutions();
        if (solutions.isEmpty()) {
            System.out.println("No solutions available for this question.");
            return solutions;
        }

        System.out.println("Solutions for \"" + question.getTitle() + "\":");
        int index = 1;
        for (Solution sol : solutions) {
            question.displaySummarySolution(index); //
            System.out.println("---------------------------");
            index++;
        }
        return solutions;
    }
}
