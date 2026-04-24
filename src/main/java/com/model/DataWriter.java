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
            userJSON.put(USER_FAV_QUESTION, user.getFavoriteQuestions());
            userJSON.put("streak", user.getStreak());
            userJSON.put("questionsViewed", user.getQuestionsViewed());
            userJSON.put("solutionsAdded", user.getSolutionsAdded());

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
            //i believe using my data constants is causing issues. im just gonna type the strings in for now.
            questionJSON.put("username", question.getUsername());
            questionJSON.put("title", question.getTitle());
            questionJSON.put("description", question.getDescription());
            questionJSON.put("language", question.getLanguage().name());
            questionJSON.put("goalTime", question.getGoalTime().name());
            questionJSON.put("difficulty", question.getDifficulty().name());
            questionJSON.put("category", question.getCategory().name());
            questionJSON.put("source", question.getSource());
            questionJSON.put("id", question.getID().toString());
            questionJSON.put("course", question.getCourse().name());
            questionJSON.put("solved", question.isSolved());

            //need to implement a way to save solutions and comments.
            //WRITING SECTIONS
            JSONArray sectionsArray = new JSONArray();

            for (Section s : question.getSections()) {
                JSONObject sectionObj = new JSONObject();
                sectionObj.put("sectionName", s.getTitle());
                sectionObj.put("content", s.getDescription());

                if(s.getImgUrl() != null){
                    sectionObj.put("imgUrl", s.getImgUrl());
                } else {
                    sectionObj.put("imgUrl", "null");
                }


                
                sectionsArray.add(sectionObj);
            }

            questionJSON.put("sections", sectionsArray);

            //WRITING COMMENTS
            JSONArray commentsArray = new JSONArray(); //way easier than object, stores multiple comments for each question
            for (Comment comment : question.getComments()) {
                JSONObject commentJSON = new JSONObject();
                commentJSON.put("username", comment.getUsername());
                commentJSON.put("rating", comment.getRating());
                commentJSON.put("content", comment.getContent());
                commentsArray.add(commentJSON);

            }
            questionJSON.put(QUESTION_COMMENTS, commentsArray); //after the comments array has added everything necessary, add it to the question JSON object

            //WRITING SOLUTION
            JSONArray solArray = new JSONArray(); //need a way to store all the solutions.
            for (Solution solution : question.getSolutions()) {
                JSONObject solutionJSON = new JSONObject();
                solutionJSON.put("username", solution.getUsername());
                solutionJSON.put("title", solution.getTitle());
                solutionJSON.put("code", solution.getContent());
                solutionJSON.put("rating", solution.getRating());
                solutionJSON.put("language", solution.getLanguage().name());
                solutionJSON.put("difficulty", solution.getDifficulty().name());
                solutionJSON.put("image", solution.getImage());

                //WRITING COMMENTS UNDER SOLUTION
                JSONArray solutionCommentsJSON = new JSONArray();
                for (Comment comment : solution.getComments()) {
                    JSONObject commentJSON = new JSONObject();
                    commentJSON.put("username", comment.getUsername());
                    commentJSON.put("content", comment.getContent());
                    commentJSON.put("rating", comment.getRating());
                    solutionCommentsJSON.add(commentJSON); //add comments to solution comments array

                }

                //RWRITING SECTIONS UNDER SOLUTION
                JSONArray solSectionsArray = new JSONArray();
                for (Section s : solution.getSections()) {
                    JSONObject sectionObj = new JSONObject();
                    sectionObj.put("sectionName", s.getTitle());
                    sectionObj.put("content", s.getDescription());

                    if(s.getImgUrl() != null){
                        sectionObj.put("imgUrl", s.getImgUrl());
                    } else {
                        sectionObj.put("imgUrl", "null");
                    }
                    
                    solSectionsArray.add(sectionObj);
                }
                solutionJSON.put("comment", solutionCommentsJSON); //add the solution comments array to the solution JSON object
                solutionJSON.put("sections", solSectionsArray); //add the solution sections array to the solution JSON object

                solArray.add(solutionJSON); //add the solution JSON object to the solutions array

            }

            questionJSON.put("solutions", solArray); //add the solutions array to the question JSON object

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
