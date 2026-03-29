package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;
/**
 * Editor Class Tested by Austin Harrelson
 */

public class Editor extends User {
    // Attributes
    private String addComment;
    private String editComment;
    private String removeComment;

    // Constructor
    public Editor(String username, String email) {
        super(UUID.randomUUID(), username, "", "", email, LocalDate.now(),Roles.EDITOR,0);
    }

    public void addQuestion(
                        User user,
                        String title,
                        String description,
                        Category category,
                        Language language,
                        String questionName,
                        GoalTime goalTime,
                        Difficulty difficulty,
                        String source,
                        boolean validCompany,
                        Course course,
                        ArrayList<Section> sections) {
        //Add the question to the QuestionList
        QuestionList.getInstance().addQuestion(user, title, description, category, language, difficulty, goalTime, validCompany, source, course, sections);
    }

    /**
     * Allows an Editor to modify an existing question.
     * @param question
     */
    public void editQuestion(Question question) {
        if (question == null) {
            return; // No question to edit
        }

        // Placeholder for when the setters is implemented in the Question class
        //question.setTitle("New Title");
        //question.setDescription("New Description");
        //question.setCategory(Category.Classes);
        //question.setLanguage(Language.JAVA);
        //question.setDifficulty(Difficulty.CHALLENGING);
    }
    
    /**
     * Allows an Editor to remove an existing question.
     * 
     * @param question the question to be removed, ignored if null
     */
    public void removeQuestion(Question question) {
        if (question == null) {
            return; // No question to remove
        }
        // Remove the question from the QuestionList
        QuestionList.getInstance().removeQuestion(question, this);
    }
}
