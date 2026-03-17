package com.model;

import java.util.ArrayList;

public class QuestionList {
    private static QuestionList instance;
    private ArrayList<Question> questionList;

    // Constructor
    private QuestionList() {
        questionList = DataLoader.getQuestions();
    }

    public ArrayList<Question> getQuestions() {
        return this.questionList;
    }

    /**
     * Returns the single & current instance of QuestionList.
     * @return The instance of QuestionList.
     */
    public static QuestionList getInstance() {
        if (instance == null) {
            instance = new QuestionList(); //if instance is null, initialize witin questionlist constructor
        }
        return instance;
    }

    /**
     * Prints all questions in the QuestionList.
     */
    public void displayAllQuestions() {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            System.out.println(question);
        }
    }
    
    /**
     * Returns a list of all questions in the QuestionList.
     * @return A complete list of all questions found within QuestionList.
     */
    public ArrayList<Question> getAllQuestions() {
        for (int i = 0; i < questionList.size(); i++) {
            questionList.add(questionList.get(i));
        }
        return questionList;
    }
    
    public ArrayList<Question> getQuestionList() {
        return this.questionList;
    }

    /**
     * Adds a new question to the list. Before adding, it checks if a question with the same ID already exists in the list.
     * @param question The question to be added to the list.
     */
    public void addQuestion(Question question) {
        for (Question ques : QuestionList.getInstance().getQuestionList()) {
            if (ques.getID().equals(question.getID())) { //change this; i lowkey dont think we should search based off ID but maybe title or something else?
                System.out.println("Question with the same ID already exists: " + question.getID());
                return;
            }
        }
        // If no duplicate ID is found, add the question to the list
        QuestionList.getInstance().getQuestionList().add(question);
    }

    /**
     * Removes a question from the list based on its ID. If a question with the specified ID is found, it will be removed from the list.
     * @param question The question to be removed from the list.
     */
    public void removeQuestion(Question question) {
        for (Question q : QuestionList.getInstance().getQuestions()) {
            if (q.getID().equals(question.getID())) {
                QuestionList.getInstance().getQuestionList().remove(q);
                return;
            }
        }
    }

    public ArrayList<Question> editQuestion(Question newQuestion) {
        for (int i = 0; i < questionList.size(); i++ ) {
            if (questionList.get(i).getID().equals(newQuestion.getID())) {
                questionList.set(i, newQuestion);
                addQuestion(newQuestion);
                return questionList;
            }
        }
        return null;
    }

    /**
     * Finds a single question by its title.
     * @param title The title of the question to find.
     * @return The question if found, otherwise null.
     */
    public Question findQuestionByTitle(String title) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if(question.getTitle().equalsIgnoreCase(title)) {
                return question;
            }
        }
        return null;
    }
    // Ensure that titles cannot match when making a question. 

    public Question findQuestionByCategory(Category category) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getCategory().equals(category)) {
                return question;
            }
        }
        return null;
    }

    public Question findQuestionByLanguage(Language language) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getLanguage().equals(language)) {
                return question;
            }
        }
        return null;
    }

    public Question findQuestionByGoalTime(GoalTime goalTime) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getGoalTime().equals(goalTime)) {
                return question;
            }
        }
        return null;
    }

    public Question findQuestionByDifficulty(Difficulty difficulty) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getDifficulty().equals(difficulty)) {
                return question;
            }
        }
        return null;
    }

    public Question findQuestionBySource(String source) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getSource().equals(source)) {
                return question;
            }
        }
        return null;
    }

    public Question findQuestionByCourse(String course) {
        for (Question question : QuestionList.getInstance().getQuestionList()) {
            if (question.getCourse().equals(course)) {
                return question;
            }
        }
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
        for (Question question : questions) {
            int n = question.getTitle().length();
            for (int i = 0; i < n-1; i++) {
                for (int j = 0; j < n-i-1; j++) {
                    // Compare titles of two adjacent question objects
                    if (questions.get(j).getTitle().compareToIgnoreCase(questions.get(j+1).getTitle()) > 0) {
                        // Swap question objects in the arraylist
                        Question temp = questions.get(j);
                        questions.set(j, questions.get(j+1));
                        questions.set(j+1, temp);
                    }
                }
            }
        }
        return questions.toString();
    }

    public String sortCourse(ArrayList<Question> questions) {
        for (Question question : questions) {
            int n = questions.size();
            for (int i = 0; i < n-1; i++) {
                for (int j = 0; j < n-i-1; j++) {
                    // Compare courses of two adjacent question objects
                    if (questions.get(j).getCourse().compareTo(questions.get(j+1).getCourse()) > 0) {
                        // Swap question objects in the arraylist
                        Question temp = questions.get(j);
                        questions.set(j, questions.get(j+1));
                        questions.set(j+1, temp);
                    }
                }
            }
        }
        return questions.toString();
    }

    /**
     * Sorts the questions list by programming language
     * @param questions
     * @return The language of the first question
     */
    public Language sortLang(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getLanguage().compareTo(questions.get(j+1).getLanguage()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);

                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getLanguage();
    }

    public GoalTime sortTime(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getGoalTime().compareTo(questions.get(j+1).getGoalTime()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);
                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getGoalTime();
    }

    public Difficulty sortDiffculty(ArrayList<Question> questions) {
        int n = questions.size();
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (questions.get(j).getDifficulty().compareTo(questions.get(j+1).getDifficulty()) > 0) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);
                }
            }
        }
        return questions.isEmpty() ? null : questions.get(0).getDifficulty();
    }

}
