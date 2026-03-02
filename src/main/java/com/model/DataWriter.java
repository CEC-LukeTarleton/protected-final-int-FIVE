package com.model;

import javax.JsonWriter;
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
        JsonWriter jsonWriter = new JsonWriter(USER_FILE_NAME);

        } catch (IOException e) {
            e.printStackTrace();
    }

    public void saveQuestions() {
    }
}
