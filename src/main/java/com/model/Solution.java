package com.model;

import java.util.ArrayList;

/**
 * The solution class represents a solution to a question in the question application.
 * This class contains the attributes and method related to a solution. Which includes contet, username, comments, sections etc.
 */
public class Solution {

    // Private attributes for the solution class
    // private boolean approveSolution; might not need anymore.
    private String username;
    private String image;
    private String Title;
    private String content;
    private double rating;
    private Language language;
    private Difficulty difficulty;
    private ArrayList<Comment> commentList;
    private ArrayList<Section> sections;

    /**
     * Constructor a new Solution instance.
     *
     * @param content   the text content of the solution
     * @param username  the username of the person who submitted the solution
     * @param language  the programming language used in the solution
     * @param difficulty the difficulty level of the related questions
     * @param image image reference (e.g., Url or file path)
     */
    public Solution(String content,
                    String Title,
                    String username,
                    Language language,
                    Difficulty difficulty,
                    String image,
                    double rating,
                    ArrayList<Section> sections) {
        this.content = content;
        this.Title = Title;
        this.username = username;
        this.language = language;
        this.difficulty = difficulty;
        this.image = image;
        this.rating = rating;
        this.commentList = new ArrayList<>();
        this.sections = sections != null ? sections : new ArrayList<>(); // Initialize sections with provided list or an empty list if null
    }

    /**
     * Constructor a new Solution (Without Image).
     *
     * @param content   the text content of the solution
     * @param username  the username of the person who submitted the solution
     * @param language  the programming language used in the solution
     * @param difficulty the difficulty level of the related questions
     */
    public Solution(String content,
                    String Title,
                    String username,
                    Language language,
                    Difficulty difficulty,
                    double rating,
                    ArrayList<Section> sections) {
        this.content = content;
        this.Title = Title;
        this.username = username;
        this.language = language;
        this.difficulty = difficulty;
        this.rating = rating;
        this.commentList = new ArrayList<>();
        this.sections = sections != null ? sections : new ArrayList<>(); // Initialize sections with provided list or an empty list if null
    }
    /**
     * Gets the content of the solution.
     * @return Type String which containts the content of the solution.
     */
    public String getContent() {
        return content;
    }

    /**
     * Gets the title of the solution.
     * @return
     */
    public String getTitle() {
        return Title;
    }
    /**
     * Gets the username of the person who submitted the solution.
     * @return the username of the person who added the solution.
     */
    public String getUsername() {
        return username;
    }
    /**
     * Gets the rating of the solution.
     * @return returns the rating of the solution as a double value.
     */
    public double getRating() {
        return rating;
    }
    /**
     * Gets the programming language used in the solution.
     * @return returns the enumeration of the programming language used in the solution.
     */
    public Language getLanguage() {
        return language;
    }
    /**
     * Gets the diffculty level of the question.
     * @return returns the enumeration of the difficulty level of the question related to the solution.
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }
    /**
     * Gets the image reference of the solution.
     * @return returns the image reference (e.g., URL or file path) of the solution.
     */
    public String getImage() {
        return image;
    }
    /**
     * Approves the solution, marking it as vaild.
     * @return returns true if the solution is approved, false otherwise.
     */
    // public boolean approveSolution() { might not need rn
    //     approveSolution = true;
    //     return approveSolution;
    // }
    /**
     * Gets the sections of the solution.
     * @return returns the sections of the solution.
     */
    public ArrayList<Section> getSections() {
        return sections;
    }
    /**
     * Gets the comments of the solution.
     * @return returns the comments of the solution.
     */
    public ArrayList<Comment> getComments() {
        return commentList;
    }

    /**
     * Gets all details of the solution.
     */
    public void getAllSolutions() {
        System.out.println("Solution:");
        System.out.println("Username: " + username);
        System.out.println("Language: " + language);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Content: " + content);
        // System.out.println("Approved: " + approveSolution);
        System.out.println("Rating: " + rating);
        System.out.println("Total Comments: " + commentList.size());

        displayComment();
    }

    public void addSection(Section section) {
        sections.add(section);
    }
    /**
     * Displays the number of comments for the solution.
     * @return returns the number of comments for the solution as a double value.
     */
    public double displayCommentCount() {
        return commentList.size();
    }
    /**
     * Displays the comments for the solution. This method prints out all comments associated with the solution.
     */
    public void displayComment() {
        for (Comment comment : commentList) {
            System.out.println(comment);
        }
    }
    /**
     * Adds a comment to the solution.
     * @param comment
     * @return Returns a string confimrming the comment has been added to the solution.
     */
    public String addComment(Comment comment) {
        commentList.add(comment);
        return "Comment added";
        
    }
    /**
     * Gets the count of comments for the solution.
     * @return returns the count of comments for the solution as a double value.
     */
    public double getCommentCount() {
        return commentList.size();
    }
    /**
     * Approves a comment on the solution
     * @param comment
     * @return returns true if the comment is approved, false otherwise.
     */
    public boolean approveComment(Comment comment) {
        return comment.approveComment();
    }
    /**
     * Upvotes a comment on the solution.
     * @param comment
     */
    private void upvoteComment(Comment comment) {
        comment.upvote();
    }
    /**
     * Gets the number of upvotes for a comment on the solution.
     * @param comment
     * @return returns the number of upvotes for the specified comment.
     */
    public int getUpvotes(Comment comment) {
        return comment.getUpvotes();
    }
    /**
     * Downvotes a comment on the solution.
     * @param comment
     */
    private void downvoteComment(Comment comment) {
        comment.downvote();
    }
    /**
     * Gets the number of downvotes for a comment on the solution.
     * @param comment
     * @return returns the number of downvotes for the specified comment.
     */
    public int getDownvotes(Comment comment) {
        return comment.getDownvotes();
    }

}



