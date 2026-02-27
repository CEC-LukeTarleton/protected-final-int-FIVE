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

}
