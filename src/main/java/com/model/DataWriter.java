package com.model;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * This class is responsible for writing data to files. It will handle saving user and question data to their respective files.
 */
public class DataWriter extends DataConstants {
    
    /**
     * Saves the list of users to a file. This method will serialize the user data and write it to a designated file for persistent storage.
     */
    public void saveUsers() {
        JSONArray usersJSON = new JSONArray();
        UserList users = UserList.getInstance();

        for (User user: users) {
            JSONObject userJSON = new JSONObject();

            userJSON.put(USER_USERNAME, user.getUsername());
            userJSON.put(USER_PASSWORD, user.getPassword());
            userJSON.put(USER_EMAIL, user.getEmail());
            userJSON.put(USER_USCID, user.getUSCID());
            userJSON.put(USER_ROLE, user.getRole().toString());
            userJSON.put(USER_ID, user.getUserID().toString());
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
     * Saves the list of questions to a file. This method will serialize the question data and write it to a designated file for persistent storage.
     */
    public void saveQuestions() {
        JSONArray questionsJSON = new JSONArray();

        for (Question question: QuestionList.getInstance().getQuestion()) {
            JSONObject questionJSON = new JSONObject();
            questionJSON.put(QUESTION_COMMENTS, question.getComments());
            //questionJSON.put(QUESTION_FILE_NAME_STRING, question.getFileName());
            //questionJSON.put(QUESTION_SEARCH_TITLE, question.getSearchTitle());
            questionJSON.put(QUESTION_DESCRIPTION, question.getDescription());
            questionJSON.put(QUESTION_LANGUAGE, question.getLanguage());
            questionJSON.put(QUESTION_TITLE, question.getTitle());
            questionJSON.put(QUESTION_GOAL_TIME, question.getGoalTime());
            questionJSON.put(QUESTION_DIFFICULTY, question.getDifficulty());
            questionJSON.put(QUESTION_CATEGORY, question.getCategory());
            questionJSON.put(QUESTION_SOURCE, question.getSource());

            questionsJSON.add(question);
        }

        try (FileWriter file = new FileWriter(QUESTION_FILE_NAME_STRING)) {
            file.write(questionsJSON.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
