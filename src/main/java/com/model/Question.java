package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Question Class Tested by Austin Harrelson
 */
/**
 * The Question class represents a coding question in the system. It contains
 * attributes such as title, description, category, language, and difficulty
 * level. The class also includes methods for managing comments and sections
 * related to the question.
 */
public class Question {

    // Protected attributes
    protected String username;
    protected String title;
    protected String description;
    protected Category category;
    protected Language language;
    protected GoalTime goalTime;
    protected Difficulty difficulty;
    protected String source;
    protected boolean validCompany;
    protected Course course;
    protected UUID id;
    protected LocalDate date; //add this to constructors; but how?
    protected Boolean solved; //whether or not this question has a solution added.

    // Private attributes
    private ArrayList<Solution> solutions;
    private ArrayList<Section> sections;
    private ArrayList<Comment> comments;

    /**
     * Constructs a new Question instance.
     *
     * @param title display's title of the question
     * @param description the text description of the question
     * @param category the category the question belongs to
     * @param language the programming language associated with the question
     * @param goalTime the recommended time to solve the question
     * @param difficulty the difficulty level of the question
     * @param source the origin of the question
     * @param validCompany whether the question is verified as a real company
     * question
     * @param course the course associated with the question, if applicable
     * @param id2
     */
    public Question(String username,
            String title,
            String description,
            Category category,
            Language language,
            GoalTime goalTime,
            Difficulty difficulty,
            String source,
            boolean validCompany,
            Course course, UUID id2, //uuid will be null its okay; this will be generated in here.
            ArrayList<Section> sections,
            boolean solved
    ) {

        this.username = username;
        this.title = title;
        this.description = description;
        this.category = category;
        this.language = language;
        this.goalTime = goalTime;
        this.difficulty = difficulty;
        this.source = source;
        this.validCompany = validCompany;
        this.course = course;
        this.id = UUID.randomUUID();
        this.solved = solved;

        // Initalized creation of array list
        this.solutions = new ArrayList<>();
        this.sections = sections != null ? sections : new ArrayList<>(); // Initialize sections with provided list or an empty list if null
        this.comments = new ArrayList<>();
    }

    // Getter Methods for Question attributes
    /**
     * Gets the title of the question.
     *
     * @return type string representing the title of the question
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the username of the user who posted the question.
     *
     * @return type string representing the username of the user.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the description of the question.
     *
     * @return type string represetning the desctiption of the question.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the category of the question.
     *
     * @return type Category which is an enumeration representing the category
     * of the question.
     */
    public Category getCategory() {
        return category;
    }

    /**
     * Gets the programming language of the question.
     *
     * @return type Language which is an enumeration representing the
     * programming language associated with the question.
     */
    public Language getLanguage() {
        return language;
    }

    /**
     * Gets the unique goal time of how long the question should take to solve.
     *
     * @return type goalTime which is an enmumeration represtning that time.
     */
    public GoalTime getGoalTime() {
        return goalTime;
    }

    /**
     * Gets the difficulty level of the question.
     *
     * @return type Difficulty which is an enumeration representing the
     * difficulty level of the question.
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Gets the source of the question. or in other words, where the question is
     * from.
     *
     * @return type String representing the source of the question.
     */
    public String getSource() {
        return source;
    }

    /**
     * Gets the tags associated with the question, which may include language,
     * @return arraylist of strings of the tags. (category, course, language, and goal time)
     */
    public ArrayList<String> getTags() {
        ArrayList<String> tags = new java.util.ArrayList<>();

        if (language != null) {
            tags.add(language.toString());
        }
        if (category != null) {
            tags.add(category.toString());
        }
        if (course != null) {
            tags.add(course.toString());
        }
        if (goalTime != null) {
            tags.add(goalTime.toString());
        }

        return tags;
    }

    /**
     * Gets the validity of the company associated with the question.
     *
     * @return type boolean representing whether the company is valid.
     */
    public boolean isValidCompany() {
        return validCompany;
    }

    /**
     * Gets the course assocaited with the question.
     *
     * @return type Course which is an enumeration representing the course
     * associated with the question.
     */
    public Course getCourse() {
        if (course == null) {
            return Course.NA;
        }
        return course;
    }

    /**
     * Gets the unique student ID of a specific question.
     *
     * @return tyoe String representing the student ID of the user.
     */
    public String getID() {
        return id.toString();
    }

    /**
     * Returns whether the question has been solved or not. A question is
     * considered.
     *
     * @return whether question is solved or not
     */
    public boolean isSolved() {
        return solved;
    }

    // Comment methods
    /**
     * Displays the total number of comments associated with the question.
     *
     * @return type double representing the total number of comments.
     */
    public double displayCommentCount() {
        System.out.println("Total Comments: " + comments.size());
        return comments.size();
    }

    /**
     * Displays the contents of all comments associated with the question.
     */
    public void displayComment() {
        for (Comment comment : comments) {
            System.out.println(comment);
        }
    }

    /**
     * Gets the list of comments associated with the question.
     *
     * @return type ArrayList<Comment> which is a list of Comments associated
     * with the question.
     */
    public ArrayList<Comment> getComments() {
        return comments;
    }

    /**
     * Adds a comment to the current question.
     *
     * @param comment the comment that is added to the question.
     * @return type String confirming the comment was added.
     *
     */
    public String addComment(Comment comment) {
        comments.add(comment);
        return "comment added";
    }

    /**
     * Adds a section to the given question.
     *
     * @param section
     * @return string indicated section was added
     */
    public String addSection(Section section) {
        sections.add(section);
        return "section added";
    }

    /**
     * adds a solution to the current question.
     *
     * @param solution the solution that is added to the question.
     * @return type String confirming the solution was added.
     */
    public String addSolution(Solution solution) {

        for (Solution s : solutions) {
            if (solution == s) {
                return "solution already exists";
            }
        }

        solutions.add(solution);
        return "solution added";
    }

    /**
     * removes the solution at given index IF user is qualified to do so.
     *
     * @param question
     * @param index
     * @return
     */
    public void removeSolution(Solution solution) {
        solutions.remove(solution);
    }

    /**
     * Gets the total number of comments associated with the question.
     *
     * @return returns type double representing the total number of comments.
     */
    public double getCommentCount() {
        return comments.size();
    }

    /**
     * Gets the content of a specific comment based on its index in the list.
     *
     * @param index the index of the comment to retrieve.
     * @return the content of the comment at the specified index, or an error
     * message if the index is invalid.
     */
    public String getComment(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getContent();
        } else {
            return " Invalid Comment";
        }
    }

    /**
     * Removes a comment from the question based on its index in the list. WIP
     *
     * @param index
     * @return true if the comment was successfully removed, false otherwise.
     */
    // public boolean removeComment(Comment comment) {
    //     if (!username.equals(comments.get(index).getUsername())) {
    //         System.out.println("You can only remove your own comment.");
    //         return false;
    //     }
    //     if (index >= 0 && index < comments.size()) {
    //         comments.remove(index);
    //         return true;
    //     }
    //     System.out.println("Invalid comment index. Comment not removed.");
    //     return false;
    // }
    // Functions of a comment:
    /**
     * Approves if a comment can be added to the question.
     *
     * @param index the index of the comment to approve.
     * @return true if the comment was approved, false otherwise.
     */
    public boolean approveComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).approveComment();
            return true;
        }
        return false;
    }

    /**
     * Upvotes a comment associated with the question.
     *
     * @param index the index of the comment to upvote.
     */
    private void upvoteComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).upvote();
        }
    }

    /**
     * Gets the total number of upvotes for a specific comment based on its
     * index in the list.
     *
     * @param index the index of comment to retrieve upvotes for.
     * @return type int representing the total number of upvotes for the
     * specific comment.
     */
    public int getUpvotes(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getUpvotes();
        }
        return 0;
    }

    /**
     * Downvotes a comment associated with the question.
     *
     * @param index the index of the comment to downvote.
     */
    private void downvoteComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).downvote();
        }
    }

    /**
     * Gets the total number of downvotes for a specific comment based on its
     * index in the list.
     *
     * @param index the index of comment to retrieve downvotes for.
     * @return type int representing the total number of downvotes for the
     * specific comment.
     */
    public int getDownvotes(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getDownvotes();
        }
        return 0;
    }

    /*
    * Make filter/sort for Sections based on language, difficulty, company, course for Section since they're being listed under Question.
     */
    public ArrayList<Solution> getSolutions() {
        return solutions;
    }

    public ArrayList<Solution> displaySolutions() {
        for (Solution solution : solutions) {
            System.out.println(solution);
        }
        return solutions;
    }

    // Section methods
    /*
    Make filter/sort for Solutions based on language, difficulty, company, course for Solution since they're being listed under Question.
    (For our instance, the Question class is acting as both a single question and an array/list of solutions, hense our need for sorters/filters!.)
     */
    public ArrayList<Section> getSections() {
        return sections;
    }

    /**
     * essentially a toString: displays the title, username, and description of
     * the question in a formatted way.
     */
    public void displayFull() {
        System.out.println("======================================");
        System.out.println(title + " by " + username);
        System.out.println("Difficulty: " + difficulty + " | Language: " + language + " | Goal Time: " + goalTime);
        System.out.println();
        System.out.println("Description:");
        System.out.println(description);
        System.out.println();

        if (sections != null && !sections.isEmpty()) { //if they got sections, print em
            for (Section section : sections) {
                System.out.println(section.getTitle());
                System.out.println(section.getDescription());
                System.out.println();
            }
        }
    }

    /**
     * displays all solutions details.
     */
    public ArrayList<Solution> displayFullSolutions() {

        for (Solution solution : solutions) {
            System.out.println("======================================");
            System.out.println("Solution by " + solution.getUsername());
            System.out.println("Content: " + solution.getContent());

            if (!solution.getSections().isEmpty()) { //if they got sections, print em
                for (Section s : solution.getSections()) {
                    System.out.println(s.getTitle());
                    System.out.println(s.getDescription());
                    System.out.println();
                }

            }
            System.out.println("Language: " + solution.getLanguage());
            System.out.println("Difficulty: " + solution.getDifficulty());
            System.out.println("Rating: " + solution.getRating());
            System.out.println("Total Comments: " + solution.displayCommentCount());
            System.out.println();

            return solutions;
        }
        return solutions;
    }

    public void displaySummarySolution(int index) {
        System.out.println(index + ". " + "Solution by " + solutions.get(index - 1).getUsername()
                + " | Language: " + solutions.get(index - 1).getLanguage()
                + " | Difficulty: " + solutions.get(index - 1).getDifficulty()
                + " | Rating: " + solutions.get(index - 1).getRating());
    }

    /**
     * This is what the user will see first; essentially just title n username
     * of question but with an index at the beginning.
     *
     * @param index the index of the question in the list of questions, used for
     * display purposes.
     */
    public void displaySummary(int index) {

        System.out.println(index + ". " + this.title + " by " + this.username + " | Difficulty: " + this.difficulty);

    }

}
