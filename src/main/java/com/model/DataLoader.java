package com.model;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

//org has read lines why
public class DataLoader extends DataConstants {

    /**
     * Gets the users from JSON file
     *
     * @return
     */
    public ArrayList<User> getUsers() {
        ArrayList<User> users = new ArrayList<User>();

        try {

            FileReader reader = new FileReader(USER_FILE_NAME);
            JSONArray peopleJSON = (JSONArray) new JSONParser().parse(reader);

            for (int i = 0; i < peopleJSON.size(); i++) { //iterate through the array of users in the JSON file
                JSONObject personJSON = (JSONObject) peopleJSON.get(i);
                String username = (String) personJSON.get(USER_USERNAME);
                String password = (String) personJSON.get(USER_PASSWORD);
                String email = (String) personJSON.get(USER_EMAIL);
                String USCID = (String) personJSON.get(USER_USCID);
                Roles role = (Roles) personJSON.get(USER_ROLE);
                UUID id = UUID.fromString(((String) personJSON.get(USER_ID)));

                String dobString = (String) personJSON.get(USER_DOB); //this doesnt actually exist in the JSON yet, but when it does we can do this
                LocalDate dob = LocalDate.parse(dobString); //searched this online on how to parse.

                //LocalDate DOB? how do i read this in? also this isn't in the json file, but how do we add it--
                //->since LocalDate DOB is its own class? 
                User user = new User(username, password, email, USCID, dob, role);
                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

    /**
     * Gets questions from JSON File
     *
     * @return
     */
    public ArrayList<QuestionList> getQuestions() {
        ArrayList<QuestionList> questions = new ArrayList<QuestionList>();

        try {

            FileReader reader = new FileReader(QUESTION_FILE_NAME_STRING);
            JSONArray questionsJSON = (JSONArray) new JSONParser().parse(reader);

            for (int i = 0; i < questionsJSON.size(); i++) {
                JSONObject questionJSON = (JSONObject) questionsJSON.get(i);
                String username = (String) questionJSON.get(QUESTION_USERNAME);
                String title = (String) questionJSON.get(QUESTION_TITLE);
                String description = (String) questionJSON.get(QUESTION_DESCRIPTION);
                String language = (String) questionJSON.get(QUESTION_LANGUAGE);
                String goalTime = (String) questionJSON.get(QUESTION_GOAL_TIME);
                String difficulty = (String) questionJSON.get(QUESTION_DIFFICULTY);
                String category = (String) questionJSON.get(QUESTION_CATEGORY);
                String source = (String) questionJSON.get(QUESTION_SOURCE);

                //question list isn't done so i cant test if this works
                QuestionList question = new QuestionList(username, title, description, language, goalTime, difficulty, category, source);

                //get comments for each question.
                JSONArray questionCommentsJSON = (JSONArray) questionJSON.get(QUESTION_COMMENTS);

                if (questionCommentsJSON != null) { //check if null first, if null then theres no comments

                    for (int j = 0; j < questionCommentsJSON.size(); j++) {
                        JSONObject commentJSON = (JSONObject) questionCommentsJSON.get(j);
                        String commentUsername = (String) commentJSON.get(QUESTION_COMMENTS_USERNAME);
                        String commentRating = (String) commentJSON.get(QUESTION_COMMENTS_RATING);
                        String commentComment = (String) commentJSON.get(QUESTION_COMMENTS_COMMENT);

                        double commentRate = Double.parseDouble(commentRating); //convert string to int for rating

                        Comment comment = new Comment(commentUsername, commentComment, commentRate);
                        question.addComment(comment); //this is also not defined yet, i cant test if this works.
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        //solutions for each question
        JSONArray solutionsJSON = (JSONArray) questionJSON.get(QUESTION_SOLUTIONS);
        if (solutionsJSON != null) {
            try {

                for (int k = 0; k < solutionsJSON.size(); k++) {
                    JSONObject solutionJSON = (JSONObject) solutionsJSON.get(k);
                    String solutionUsername = (String) solutionJSON.get(QUESTION_SOLUTION_USERNAME);
                    String code = (String) solutionJSON.get(QUESTION_SOLUTION_CODE);
                    Solution solution = new Solution(solutionUsername, code); //our solution json doesn't match up with our solution constructor, this is a placeholder.

                    //comments for each solution
                    JSONArray solCommentsJSON = (JSONArray) solutionJSON.get("comment");
                    if (solCommentsJSON != null) {

                        for (int m = 0; m < solCommentsJSON.size(); m++) {
                            JSONObject comJSON = (JSONObject) solCommentsJSON.get(m);
                            String commentUser = (String) comJSON.get("username");
                            String commentText = (String) comJSON.get("comment");
                            //maybe comment should just be the same comment in questions?
                            //if it isn't, then this would just be username and comment text? 
                            solution.addComment(new Comment(commentUser, commentText)); //same thing here; comment json doesnt match up with solution add comment.
                        }
                    }

                    question.addSolution(sol);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        return questions;

    }
}
