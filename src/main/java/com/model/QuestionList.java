package com.model;

import java.util.ArrayList;

import javafx.scene.chart.PieChart;

public class QuestionList {
    private static QuestionList instance;

    // Constructor 
    private QuestionList() {
    }

    public static QuestionList getInstance() {
        if (instance == null) {
            DataLoader.
            instance = new QuestionList();
        }
        return instance;
    }

    public QuestionList displayAllQuestions() {
        return null;
    }

    public ArrayList<Question> getQuestion() {
        return null;
    }

    public ArrayList<Question> addQuestion() {
        return null;
    }

    public ArrayList<Question> removeQuestion() {
        return null;
    }

    public ArrayList<Question> editQuestion() {
        return null;
    }

    public Question findQuestion() {
        return null;
    }

    public Question findQuestion(String title) {
        return null;
    }

    public Question findQuestion(Category category) {
        return null;
    }

    public Question findQuestion(Language language) {
        return null;
    }

    public Question findQuestion(GoalTime goalTime) {
        return null;
    }

    public Question findQuestion(Difficulty difficulty) {
        return null;
    }

    public Question findQuestion(String company) {
        return null;
    }

    public Question findQuestionBySource(String source) {
        return null;
    }

    public Question findQuestionByCourse(String course) {
        return null;
    }

    public ArrayList<Question> filterQuestion(ArrayList<Question> questions,
                                            String title,
                                            Category category,
                                            Language language,
                                            Difficulty difficulty) {
        return null;
    }

    public String sortTitle(ArrayList<Question> questions) {
        return null;
    }

    public String sortCourse(ArrayList<Question> questions) {
        return null;
    }

    public Language sortLang(ArrayList<Question> questions) {
        return null;
    }

    public GoalTime sortTime(ArrayList<Question> questions) {
        return null;
    }

    public Difficulty sortDiffculty(ArrayList<Question> questions) {
        return null;
    }

}
