package com.model;

import java.util.ArrayList;

public class Solution {

    // Private attributes for the solution class
    private boolean approveSolution;
    private String username;
    private String image;
    private String content;
    private int rating;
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
                    String image) {
        this.content = content;
        this.username = username;
        this.language = language;
        this.difficulty = difficulty;
        this.image = image;
        this.commentList = new ArrayList<>();
        this.section = new ArrayList<>();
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
        return this.difficulty;
    }

    public String getImage() {
        return this.image;
    }

    public boolean approveSolution(Solution sol) {
        return false;
    }

    public ArrayList<Section> getSections() {
        return this.section;
    }

    public ArrayList<Comment> getComments() {
        return this.commentList;
    }

    public void getAllSolutions() {

    }

    public double displayCommentCount() {
        return 0;
    }

    public void displayComment() {
        for (Comment comment : commentList) {
            System.out.println(comment);
        }
    }

    public String addComment() {
        commentList.add(new Comment());
        return "Comment added";
    }

    public double getCommentCount() {
        return commentList.size();
    }

    public String getComment() {
        return commentList.get(0).getContent();
    }

    public boolean approveComment() {
        if (commentList.size() > 0) {
            return true;
        }
        else {
            return false;
        }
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



