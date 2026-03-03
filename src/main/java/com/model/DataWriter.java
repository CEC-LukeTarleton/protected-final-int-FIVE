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
        JSONArray usersJSON = UserList.getInstance();
        JSONObject userJSON = new JSONObject();
        String userID = USER_ID;
        User user = UserList.getInstance().getUser(userID);

        for (User userInList: usersJSON) {
            if(user == userInList) {
                // Updates current user to the new user data
                userJSON.put(USER_USERNAME, user.getUsername());
                userJSON.put(USER_PASSWORD, user.getPassword());
                userJSON.put(USER_EMAIL, user.getEmail());
                userJSON.put(USER_USCID, user.getUSCID());
                userJSON.put(USER_ROLE, user.getRole().toString());
                userJSON.put(USER_ID, userID);
                userJSON.put(USER_FAV_QUESTION, user.getFavoriteQuestions().toString());
                
                usersJSON.set(usersJSON.indexOf(user), userJSON);
            } else {
                // If not detected within the JSON, add the new user to the JSON array
                usersJSON.add(userJSON);
            }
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
        JSONObject questionJSON = new JSONObject();
        for (Question question: questionsJSON) {
            questionJSON.put(QUESTION_COMMENTS, question.getComments());
            questionJSON.put(QUESTION_FILE_NAME_STRING, question.getFileName());
            //questionJSON.put(QUESTION)
            questionJSON.put(QUESTION_SEARCH_TITLE, question.getSearchTitle());
            questionJSON.put(QUESTION_DESCRIPTION, question.getDescription());
            questionJSON.put(QUESTION_LANGUAGE, question.getLanguage());
            questionJSON.put(QUESTION_TITLE, question.getTitle());
            questionJSON.put(QUESTION_GOAL_TIME, question.getGoalTime());
            questionJSON.put(QUESTION_DIFFICULTY, question.getDifficulty());
            questionJSON.put(QUESTION_CATEGORY, question.getCategory());
            questionJSON.put(QUESTION_SOURCE, question.getSource());

            questionsJSON.add(questionJSON);
        }

        try (FileWriter file = new FileWriter(QUESTION_FILE_NAME)) {
            file.write(questionsJSON.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
