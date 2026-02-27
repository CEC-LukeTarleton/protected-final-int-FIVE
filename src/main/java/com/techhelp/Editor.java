package com.techhelp;

import java.util.ArrayList;

public class Editor extends User {
    // Attributes
    private String addComment;
    private String editComment;
    private String removeComment;
    private ArrayList<Question> createdQuestions;

    // Constructor
    public Editor(String username, String email) {
        super(username, email);
    }

    public void addQuestion(String title, String description, Category category,
                            Language language, String questionName, GoalTime goalTime,
                            Difficulty difficulty, String source, boolean validCompany,
                            String course) {
    
    }

    public void editQuestion(Question question) {
    }
    
    public void removeQuestion(Question question) {
    }
}
