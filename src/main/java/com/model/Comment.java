package com.model;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Class for user submitted comments on a soultion or questions
 */
public class Comment {

    // Protected attributes
    protected int comID;
    protected String content;
    protected boolean approveComment;

    // Private attributes
    private String username;
    private Double rating;
    private LocalDateTime date;
    private int upVotes;
    private int downVotes;
    private ArrayList<Comment> replies;
    private ArrayList<Section> sections;

    /**
     * Constructs a Comment with parsing logic
     *
     * @param username The author of the comment
     * @param content The test content of the coment
     * @param rating The numeric rating
     */
    public Comment(String username, String content, double rating) {
        this.username = username;
        this.content = content;
        this.rating = rating;
        this.date = LocalDateTime.now();
        this.replies = new ArrayList<>();
        this.sections = new ArrayList<>();
        this.upVotes = 0;
        this.downVotes = 0;
        this.approveComment = false;
    }

    /**
     * Gets the text content of the comment
     *
     * @return The test of the comment
     */
    public String getContent() {
        return content;
    }

    /**
     * Gets the username from the comment
     *
     * @return The string username of the author
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the timestamp of when the comment was made
     *
     * @return The LocalDateTime representing the post date and time
     */
    public LocalDateTime getTimestamp() {
        return date;
    }

    /**
     * Gets the total number of upvotes
     *
     * @return The int count of upvotes
     */
    public int getUpvotes() {
        return upVotes;
    }

    /**
     * Gets the total number of downvotes
     *
     * @return The int count of downvotes
     */
    public int getDownvotes() {
        return downVotes;
    }

    /**
     * Gets the numeric rating of the comment
     *
     * @return
     */
    public double getRating() {
        return rating;
    }

    /**
     * Gets the total number of replies under a comment
     *
     * @reuturn An ArrayList of Comment objects
     */
    public ArrayList<Comment> getAllComments() {
        return this.replies;
    }

    /**
     * Gets the unqiue comment ID
     *
     * @return The int count of downvotes
     */
    public int getID() {
        return comID;
    }

    /**
     * Increments the upvote by one
     */
    public void upvote() {
        this.upVotes++;
    }

    /**
     * Increments the downvote by one
     */
    public void downvote() {
        this.downVotes++;
    }

    /**
     * Displays the author of comment, rating and content
     */
    public void displayComment() {
        System.out.println(username + " (" + rating + ") " + content);
    }

    /**
     * Marks comment as approved
     *
     * @return true when approved
     */
    public boolean approveComment() {
        this.approveComment = true;
        return true;
    }

    /**
     * Gets a list of nested reply comments
     *
     * @return An ArrayList containing replies for a Comment
     */
    public ArrayList<Comment> getReplies() {
        return replies;
    }
}
