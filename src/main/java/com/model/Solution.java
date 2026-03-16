package com.model;

import java.util.ArrayList;

public class Solution {

    // Private attributes for the solution class
    private boolean approveSolution;
    private String username;
    private String image;
    private String content;
    private double rating;
    private Language language;
    private Difficulty difficulty;
    private ArrayList<Comment> commentList;
    private ArrayList<Section> section;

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
                    String username,
                    Language language,
                    Difficulty difficulty,
                    String image,
                    double rating) {
        this.content = content;
        this.username = username;
        this.language = language;
        this.difficulty = difficulty;
        this.image = image;
        this.rating = rating;
        this.commentList = new ArrayList<>();
        this.section = new ArrayList<>();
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
                    String username,
                    Language language,
                    Difficulty difficulty,
                    double rating) {
        this.content = content;
        this.username = username;
        this.language = language;
        this.difficulty = difficulty;
        this.rating = rating;
        this.commentList = new ArrayList<>();
        this.section = new ArrayList<>();
    }

    public String getContent() {
        return content;
    }

    public String getUsername() {
        return username;
    }

    public double getRating() {
        return rating;
    }

    public Language getLanguage() {
        return language;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getImage() {
        return image;
    }

    public Question getQuestion() {
        //get the question this solution is attached to.
        return null;
    }

    public boolean approveSolution() {
        approveSolution = true;
        return approveSolution;
    }

    public ArrayList<Section> getSections() {
        return section;
    }

    public ArrayList<Comment> getComments() {
        return commentList;
    }

    public void getAllSolutions() {
        System.out.println("Solution:");
        System.out.println("Username: " + username);
        System.out.println("Language: " + language);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Content: " + content);
        System.out.println("Approved: " + approveSolution);
        System.out.println("Rating: " + rating);
        System.out.println("Total Comments: " + commentList.size());

        displayComment();
    }

    public double displayCommentCount() {
        return commentList.size();
    }

    public void displayComment() {
        for (Comment comment : commentList) {
            System.out.println(comment);
        }
    }

    public String addComment(Comment comment) {
        commentList.add(comment);
        return "Comment added";
    }

    public double getCommentCount() {
        return commentList.size();
    }

    public boolean approveComment(Comment comment) {
        return comment.approveComment();
    }

    private void upvoteComment(Comment comment) {
        comment.upvote();
    }

    public int getUpvotes(Comment comment) {
        return comment.getUpvotes();
    }

    private void downvoteComment(Comment comment) {
        comment.downvote();
    }

    public int getDownvotes(Comment comment) {
        return comment.getDownvotes();
    }

}



