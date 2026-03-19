package com.model;

import java.io.FileWriter;
import java.util.ArrayList;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 * This class is responsible for writing data to files. It will handle saving
 * user and question data to their respective files.
 */
public class DataWriter extends DataConstants {

    /**
     * Saves the list of users to a file. This method will serialize the user
     * data and write it to a designated file for persistent storage.
     */
    public static void saveUsers() {
        JSONArray usersJSON = new JSONArray();
        ArrayList<User> users = UserList.getInstance().getUserList();

        for (User user : users) {
            JSONObject userJSON = new JSONObject();

            userJSON.put(USER_USERNAME, user.getUsername());
            userJSON.put(USER_PASSWORD, user.getPassword());
            userJSON.put(USER_EMAIL, user.getEmail());
            userJSON.put(USER_USCID, user.getUSCID());
            userJSON.put(USER_DOB, user.getDOB().toString());
            userJSON.put(USER_ROLE, user.getRole().toString());
            userJSON.put(USER_ID, user.getGenUUID().toString());
            userJSON.put(USER_FAV_QUESTION, user.getFavoriteQuestions().toString());

            usersJSON.add(userJSON);
        }

        try (FileWriter file = new FileWriter(USER_FILE_NAME)) {
            file.write(usersJSON.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves the list of questions to a file. This method will serialize the
     * question data and write it to a designated file for persistent storage.
     */
    public static void saveQuestions() {
        JSONArray questionsJSONList = new JSONArray();

        for (Question question : QuestionList.getInstance().getQuestionList()) {
            JSONObject questionJSON = new JSONObject();

            //these need to be type casted to string; so call .name on the enums to get the string of their name
            questionJSON.put(QUESTION_USERNAME, question.getUsername());
            questionJSON.put(QUESTION_DESCRIPTION, question.getDescription());
            questionJSON.put(QUESTION_LANGUAGE, question.getLanguage().name());
            questionJSON.put(QUESTION_TITLE, question.getTitle());
            questionJSON.put(QUESTION_GOAL_TIME, question.getGoalTime().name());
            questionJSON.put(QUESTION_DIFFICULTY, question.getDifficulty().name());
            questionJSON.put(QUESTION_CATEGORY, question.getCategory().name());
            questionJSON.put(QUESTION_SOURCE, question.getSource());

            //need to implement a way to save solutions and comments.
            //WRITING COMMENTS
            JSONArray commentsArray = new JSONArray(); //way easier than object, stores multiple comments for each question
            for (Comment comment : question.getComments()) {
                JSONObject commentJSON = new JSONObject();
                commentJSON.put(QUESTION_COMMENTS_USERNAME, comment.getUsername());
                commentJSON.put(QUESTION_COMMENTS_RATING, comment.getRating());
                commentJSON.put(QUESTION_COMMENTS_CONTENT, comment.getContent());
                commentsArray.add(commentJSON);

            }
                questionJSON.put(QUESTION_COMMENTS, commentsArray); //after the comments array has added everything necessary, add it to the question JSON object
           
            
                //WRITING SOLUTION

                JSONArray solArray = new JSONArray(); //need a way to store all the solutions.
            for (Solution solution : question.getSolutions()) {
                JSONObject solutionJSON = new JSONObject();
                solutionJSON.put(QUESTION_SOLUTION_USERNAME, solution.getUsername());
                solutionJSON.put(QUESTION_SOLUTION_CODE, solution.getContent());
                solutionJSON.put(QUESTION_SOLUTION_RATING, solution.getRating());
                solutionJSON.put(QUESTION_SOLUTION_LANGUAGE, solution.getLanguage().name());
                solutionJSON.put(QUESTION_SOLUTION_DIFFICULTY, solution.getDifficulty().name());
                solutionJSON.put(QUESTION_SOLUTION_IMAGE, solution.getImage());

                //WRITING COMMENTS UNDER SOLUTION
                JSONArray solutionCommentsJSON = new JSONArray(); 
                for (Comment comment : solution.getComments()) {
                    JSONObject commentJSON = new JSONObject();
                    commentJSON.put(QUESTION_COMMENTS_USERNAME, comment.getUsername());
                    commentJSON.put(QUESTION_COMMENTS_CONTENT, comment.getContent());
                    commentJSON.put(QUESTION_COMMENTS_RATING, comment.getRating());
                    solutionCommentsJSON.add(commentJSON); //add comments to solution comments array

                }
                solutionJSON.put(QUESTION_SOLUTION_COMMENT, solutionCommentsJSON); //add the solution comments array to the solution JSON object

                solArray.add(solutionJSON); //add the solution JSON object to the solutions array

                
            }
            
            questionJSON.put(QUESTION_SOLUTIONS, solArray); //add the solutions array to the question JSON object

            questionsJSONList.add(questionJSON);
        }

        try (FileWriter file = new FileWriter(QUESTION_FILE_NAME_STRING)) {
            file.write(questionsJSONList.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
