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
        if()
        JSONArray usersJSON = DataLoader.getUsers();
        JSONObject userJSON = new JSONObject();
        
        for (User user: usersJSON) {
            if(userJSON == user) {
                // Updates current user to the new user data
                userJSON = getUserJSON(user);
            } else {
                // If not detected within the JSON, add the new user to the JSON array
                usersJSON.add(getUserJSON(user));
            }
        }

        try (FileWriter file = new FileWriter(USER_FILE_NAME)) {
            file.write(usersJSON.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveQuestions() {
        JSONArray questionsJSON = new JSONArray();
        for (Question question: questions) {
            questionsJSON.add(getQuestionJSON(question));
        }

        try (FileWriter file = new FileWriter(QUESTION_FILE_NAME)) {
            file.write(questionsJSON.toJSONString());
            file.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
