package com.model;

import java.util.ArrayList;
import java.util.UUID;


/**
 * The Question class represents a coding question in the system.
 * It contains attributes such as title, description, category, language, and difficulty level.
 * The class also includes methods for managing comments and sections related to the question.
 */
public class Question {
    // Protected attributes
    protected String username;
    protected String title;
    protected String description;
    protected Category category;
    protected Language language;
    protected String questionName;
    protected GoalTime goalTime;
    protected Difficulty difficulty;
    protected String source;
    protected boolean validCompany;
    protected Course course;
    protected UUID id;

    // Private attributes
    private ArrayList<Solution> solutions;
    private ArrayList<Section> sections;
    private ArrayList<Comment> comments;

    /**
     * Constructs a new Question instance.
     *
     * @param title         display's title of the question
     * @param description   the text description of the question
     * @param category      the category the question belongs to
     * @param language      the programming language associated with the question
     * @param questionName  a unique name for the question
     * @param goalTime      the recommended time to solve the question
     * @param difficulty    the difficulty level of the question
     * @param source        the origin of the question
     * @param validCompany  whether the question is verified as a real company question
     * @param course        the course associated with the question, if applicable
     * @param id2 
     */
    public Question(String username,
                    String title,
                    String description,
                    Category category,
                    Language language,
                    String questionName,
                    GoalTime goalTime,
                    Difficulty difficulty,
                    String source,
                    boolean validCompany,
                    Course course, UUID id2
                    ) {

        this.username = username;
        this.title = title;
        this.description = description;
        this.category = category;
        this.language = language;
        this.questionName = questionName;
        this.goalTime = goalTime;
        this.difficulty = difficulty;
        this.source = source;
        this.validCompany = validCompany;
        this.course = course;
        this.id = UUID.randomUUID();

        // Initalized creation of array list
        this.solutions = new ArrayList<>();
        this.sections = new ArrayList<>();
        this.comments = new ArrayList<>();
    }
    public Question(Question question) {
        this.username = question.username;
        this.title = question.title;
        this.description = question.description;
        this.category = question.category;
        this.language = question.language;
        this.questionName = question.questionName;
        this.goalTime = question.goalTime;
        this.difficulty = question.difficulty;
        this.source = question.source;
        this.validCompany = question.validCompany;
        this.course = question.course;
        this.id = question.id;

        // Initalized creation of array list
        this.solutions = new ArrayList<>(question.solutions);
        this.sections = new ArrayList<>(question.sections);
        this.comments = new ArrayList<>(question.comments);
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getUsername() {
        return username;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public Language getLanguage() {
        return language;
    }

    public GoalTime getGoalTime() {
        return goalTime;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getSource() {
        return source;
    }

    public boolean isValidCompany() {
        return validCompany;
    }
    
    public Course getCourse() {
        return course;
    }

    public String getID() {
        return id.toString();
    }

    public void getAllQuestions() {
        System.out.println("Question");
        System.out.println("Username: " + username);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Category: " + category);
        System.out.println("Language: " + language);
        System.out.println("Goal Time: " + goalTime);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Source: " + source);
        System.out.println("Valid Company: " + validCompany);
        System.out.println("Course: " + course);
        System.err.println("ID: " + id);

        System.out.println("\nSections");
        if (sections != null && !sections.isEmpty()) {
            for (Section section : sections) {
                System.out.println(section);
            }
        } else {
            System.out.println("No sections avaliable");
        }

        System.out.println("\nSolutions");
        if (solutions != null && !solutions.isEmpty()) {
            for (Solution solution : solutions) {
                System.out.println(solution);
            }
        } else {
            System.out.println("No solutions available");
        }

        System.out.println("\nComments");
        if (comments != null && !comments.isEmpty()) {
            for (Comment comment : comments) {
                System.out.println(comment);
            }
        } else {
            System.out.println("No comments available");
        }
    }

    // Comment methods
    public double displayCommentCount() {
        System.out.println("Total Comments: " + comments.size());
        return comments.size();
    }

    public void displayComment() {
        for (Comment comment : comments) {
            System.out.println(comment);
        }
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public String addComment(Comment comment) {
        comments.add(comment);
        return "comment added";
    }

    public String addSolution(Solution solution) {
        solutions.add(solution);
        return "solution added"; //confirmation for the user

    }

    public double getCommentCount() {
        return comments.size();
    }

    public String getComment(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getContent();
        } else {
            return " Invalid Comment";
        }
    }

    // Functions of a comment:
    public boolean approveComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).approveComment();
            return true;
        }
        return false;
    }

    private void upvoteComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).upvote();
        }
    }

    public int getUpvotes(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getUpvotes();
        }
        return 0;
    }

    private void downvoteComment(int index) {
        if (index >= 0 && index < comments.size()) {
            comments.get(index).downvote();
        }
    }

    public int getDownvotes(int index) {
        if (index >= 0 && index < comments.size()) {
            return comments.get(index).getDownvotes();
        }
        return 0;
    }

    // Section methods

    public ArrayList<Solution> getSolutions() {
        return solutions;
    }


    /*
    Make filter/sort for Solutions based on language, difficulty, company, course for Solution since they're being listed under Question.
    (For our instance, the Question class is acting as both a single question and an array/list of solutions, hense our need for sorters/filters!.)
    */
    
    public ArrayList<Section> getSections() {
        return sections;
    }
}

