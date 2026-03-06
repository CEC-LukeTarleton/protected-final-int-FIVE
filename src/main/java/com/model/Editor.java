package com.model;

import java.util.UUID;

public class Editor extends User {
    // Attributes
    private String addComment;
    private String editComment;
    private String removeComment;

    // Constructor
    public Editor(String username, String email) {
        super(username, "", email, "", null, Roles.EDITOR);
    }

<<<<<<< HEAD
    public void addQuestion(String title, 
                         String description,
                         Category category,
                         Language language,
                         String questionName,
                         GoalTime goalTime,
                         Difficulty difficulty,
                         String source,
                         boolean validCompany,
                         Course course) {
=======
    public void addQuestion(
                        String username,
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
                        UUID id) {
>>>>>>> 8a116081e98e725766f911678c364c9e0f478a91

        Question newQuestion = new Question(username, title, description, category, language, questionName, goalTime, difficulty, source, validCompany, course, id);
        //Add the question to the QuestionList
        QuestionList.getInstance().addQuestion(newQuestion);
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
    
    public void removeQuestion(Question question) {
        if (question == null) {
            return; // No question to remove
        }
        // Remove the question from the QuestionList
        QuestionList.getInstance().removeQuestion();
    }
}
