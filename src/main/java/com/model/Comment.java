package com.model;

import java.time.LocalDateTime;
import java.util.ArrayList;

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

    // Constructor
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

    public String getContent() {
        
        return content;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getTimestamp() {
        return date;
    }

    public int getUpvotes() {
        return upVotes;
    }

    public int getDownvotes() {
        return downVotes;
    }

    public void getAllComments() {
    }

    public int getID() {
        return comID;
    }

    public void upvote() {
        this.upVotes++;
    }

    public void downvote() {
        this.downVotes++;
    }

    public void displayComment() {
        System.out.println(username + " (" + rating + ") " + content);
    }

    public boolean approveComment() {
        this.approveComment = true;
        return true;
    }

    public ArrayList<Comment> getReplies() {
        return replies;
    }
}
