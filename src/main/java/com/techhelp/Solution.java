package com.techhelp;

import java.util.ArrayList;

public class Solution {

    // Private attributes (-)
    private boolean approveSolution;
    private String username;
    private String image;
    private String content;
    private int rating;
    private Language language;
    private Difficulty difficulty;
    private ArrayList<Comment> commentList;
    private ArrayList<Section> section;

    public Solution(String content,
                    String username,
                    String language,
                    Difficulty difficulty,
                    String image) {
    }

    public String getContent() {
        return this.content;
    }

    public String getUsername() {
        return this.username;
    }

    public int getRating() {
        return 0;
    }

    public Language getLanguage() {
        return this.language;
    }

    public Difficulty getDifficulty() {
        return null;
    }

    public String getImage() {
        return null;
    }

    public boolean approveSolution(Solution sol) {
        return false;
    }

    public ArrayList<Section> getSections() {
        return null;
    }

    public ArrayList<Comment> getComments() {
        return null;
    }

    public void getAllSolutions() {
    }

    public double displayCommentCount() {
        return 0;
    }

    public void displayComment() {
    }

    public String addComment() {
        return null;
    }

    public double getCommentCount() {
        return 0;
    }

    public String getComment() {
        return null;
    }

    public boolean approveComment() {
        return false;
    }

    private void upvoteComment() {
    }

    public int getUpvotes() {
        return 0;
    }

    private void downvoteComment() {
    }

    public int getDownvotes() {
        return 0;
    }

    public Section findSection(String title) {
        return null;
    }

    public void sortSection() {
    }

    public void displaySection() {
    }


}



