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
     * @return users from JSON file.
     */
    public static ArrayList<User> getUsers() {
        ArrayList<User> users = new ArrayList<>();

        try {

            FileReader reader = new FileReader(USER_FILE_NAME);
            JSONArray peopleJSON = (JSONArray) new JSONParser().parse(reader);

            for (int i = 0; i < peopleJSON.size(); i++) { //iterate through the array of users in the JSON file
                JSONObject personJSON = (JSONObject) peopleJSON.get(i);
                String username = (String) personJSON.get(USER_USERNAME);
                String password = (String) personJSON.get(USER_PASSWORD);
                String email = (String) personJSON.get(USER_EMAIL);
                String USCID = (String) personJSON.get(USER_USCID);

                String roleString = (String) personJSON.get(USER_ROLE); //get role as string, then convert string to enum
                Roles role = Roles.valueOf(roleString); //convert string to enum for role

                UUID id = UUID.fromString(personJSON.get(USER_ID).toString());

                String dobString = (String) personJSON.get(USER_DOB); //parse dob
                LocalDate dob = LocalDate.parse(dobString); //convert string to LocalDate for dob

                Object streakObj = personJSON.get("streak");
                int streak = (streakObj == null) ? 0 : ((Long) streakObj).intValue();

                Object questionsViewedCounter = personJSON.get("questionsViewed");
                int questionsViewed = (questionsViewedCounter == null) ? 0 : ((Long) questionsViewedCounter).intValue();

                Object solutionsAddedCounter = personJSON.get("solutionsAdded");
                int solutionsAdded = (solutionsAddedCounter == null) ? 0 : ((Long) solutionsAddedCounter).intValue();

                User user = new User(id, username, password, email, USCID, dob, role, streak, questionsViewed, solutionsAdded);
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
     * @return questions from JSON file.
     */
    public static ArrayList<Question> getQuestions() {

        ArrayList<Question> questions = new ArrayList<>();
        try {

            //LOAD QUESTIONS
            FileReader reader = new FileReader(QUESTION_FILE_NAME_STRING);
            JSONArray questionsJSON = (JSONArray) new JSONParser().parse(reader);

            for (int i = 0; i < questionsJSON.size(); i++) {
                JSONObject questionJSON = (JSONObject) questionsJSON.get(i);
                String username = (String) questionJSON.get(QUESTION_USERNAME);
                String title = (String) questionJSON.get(QUESTION_TITLE);
                String description = (String) questionJSON.get(QUESTION_DESCRIPTION);

                String languageString = (String) questionJSON.get(QUESTION_LANGUAGE); //type cast as String, then:
                Language language = Language.valueOf(languageString); //convert string to enum for language

                String goalTimeString = (String) questionJSON.get(QUESTION_GOAL_TIME);
                GoalTime goalTime = GoalTime.valueOf(goalTimeString); //convert string to GoalTime for goal time

                String difficultyString = (String) questionJSON.get(QUESTION_DIFFICULTY);
                Difficulty difficulty = Difficulty.valueOf(difficultyString); //same process here.

                String categoryString = (String) questionJSON.get(QUESTION_CATEGORY);
                Category category = Category.valueOf(categoryString); //same process here.

                String source = (String) questionJSON.get(QUESTION_SOURCE); //this is just a string already

                String courseString = (String) questionJSON.get("course"); //this is just a string already
                Course courseEnum = Course.valueOf(courseString); //convert string to enum for source

                Boolean solvedObj = (Boolean) questionJSON.get("solved");
                boolean solved = (solvedObj != null) ? solvedObj : false;

                //LOAD SECTIONS
                ArrayList<Section> section = new ArrayList<>();
                JSONArray questionSectionsJSON = (JSONArray) questionJSON.get(QUESTION_SECTIONS);
                if (questionSectionsJSON != null) { //check if null first, if null then theres no sections

                    for (int j = 0; j < questionSectionsJSON.size(); j++) {
                        JSONObject sectionJSON = (JSONObject) questionSectionsJSON.get(j);
                        String sectionName = (String) sectionJSON.get(QUESTION_SECTIONS_SECTIONNAME);
                        String sectionContent = (String) sectionJSON.get(QUESTION_SECTIONS_CONTENT);
                        String imgUrl = (String) sectionJSON.get("image");

                        section.add(new Section(sectionName, sectionContent, imgUrl));
                    }
                }
                Question question = new Question(username, title, description,
                        category, language, goalTime,
                        difficulty, source, true, courseEnum, UUID.randomUUID(), section, solved);

                //LOAD COMMENTS
                JSONArray questionCommentsJSON = (JSONArray) questionJSON.get(QUESTION_COMMENTS);

                if (questionCommentsJSON != null) { //check if null first, if null then theres no comments

                    for (int j = 0; j < questionCommentsJSON.size(); j++) {
                        JSONObject commentJSON = (JSONObject) questionCommentsJSON.get(j);
                        String commentUsername = (String) commentJSON.get(QUESTION_COMMENTS_USERNAME);
                        String commentComment = (String) commentJSON.get(QUESTION_COMMENTS_CONTENT);
                        double commentRate = (double) commentJSON.get(QUESTION_COMMENTS_RATING); //get rating as double for comment on question

                        Comment comment = new Comment(commentUsername, commentComment, commentRate);
                        question.addComment(comment);
                    }
                }

                //LOAD SOLUTIONS
                JSONArray solutionsJSON = (JSONArray) questionJSON.get(QUESTION_SOLUTIONS);
                if (solutionsJSON != null) {
                    try {

                        for (int k = 0; k < solutionsJSON.size(); k++) {
                            JSONObject solutionJSON = (JSONObject) solutionsJSON.get(k);
                            String solutionUsername = (String) solutionJSON.get(QUESTION_SOLUTION_USERNAME);
                            String solutionTitle = (String) solutionJSON.get("title");
                            String code = (String) solutionJSON.get(QUESTION_SOLUTION_CODE);
                            String langFromSol = (String) solutionJSON.get(QUESTION_SOLUTION_LANGUAGE);
                            Language languageSol = Language.valueOf(langFromSol); //convert string to enum for language in solution

                            String diffFromSol = (String) solutionJSON.get(QUESTION_SOLUTION_DIFFICULTY);
                            Difficulty diffString = Difficulty.valueOf(diffFromSol); //convert string to enum for difficulty in solution

                            String imStringSol = (String) solutionJSON.get(QUESTION_SOLUTION_IMAGE);
                            Double rating = (double) solutionJSON.get(QUESTION_SOLUTION_RATING); //get rating as double for solution

                            //sections for each solution
                            JSONArray solSectionsJSON = (JSONArray) solutionJSON.get("sections");
                            ArrayList<Section> solSections = new ArrayList<>();
                            if (solSectionsJSON != null) {
                                for (int s = 0; s < solSectionsJSON.size(); s++) {
                                    JSONObject secJSON = (JSONObject) solSectionsJSON.get(s);
                                    String secName = (String) secJSON.get("sectionName");
                                    String secContent = (String) secJSON.get("content");
                                    String secImage = (String) secJSON.get("imgUrl");
                                    solSections.add(new Section(secName, secContent, secImage));
                                }
                            }
                            Solution solution = new Solution(solutionUsername, solutionTitle, code, languageSol, diffString, imStringSol, rating, solSections);

                            //comments for each solution
                            JSONArray solCommentsJSON = (JSONArray) solutionJSON.get(QUESTION_SOLUTION_COMMENT);
                            if (solCommentsJSON != null) {

                                for (int m = 0; m < solCommentsJSON.size(); m++) {
                                    JSONObject comJSON = (JSONObject) solCommentsJSON.get(m);
                                    String commentUser = (String) comJSON.get(QUESTION_COMMENTS_USERNAME);
                                    String commentText = (String) comJSON.get(QUESTION_COMMENTS_CONTENT);
                                    rating = Double.parseDouble((String) comJSON.get(QUESTION_COMMENTS_RATING)); //get rating as double for comment on solution
                                    //maybe comment should just be the same comment in questions?
                                    //if it isn't, then this would just be username and comment text? 
                                    solution.addComment(new Comment(commentUser, commentText, rating)); //same thing here; comment json doesnt match up with solution add comment.
                                }
                            }

                            question.addSolution(solution);
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

                questions.add(question);
            }
            return questions;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }

    public static void main(String[] args) {
        DataLoader loader = new DataLoader();
        ArrayList<User> users = loader.getUsers(); //users from json file
        for (User user : users) { //for each user in users, print out their info to test if it works
            System.out.println("Username: " + user.getUsername());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Password: " + user.getPassword());
            System.out.println("USCID: " + user.getUSCID());
            System.out.println("DOB: " + user.getDOB());
            System.out.println("Streak: " + user.getStreak());
            System.out.println("----------------------");
        }

        ArrayList<Question> questions = loader.getQuestions(); //questions from json file (will be the same as questionList )

        for (Question ques : questions) { //for each question in questions, print out their info to test if it works
            System.out.println("Username: " + ques.getUsername());
            System.out.println("Title: " + ques.getTitle());
            System.out.println("Description: " + ques.getDescription());
            System.out.println("Language: " + ques.getLanguage());
            System.out.println("Goal Time: " + ques.getGoalTime());
            System.out.println("Difficulty: " + ques.getDifficulty());
            System.out.println("Category: " + ques.getCategory());
            System.out.println("Source: " + ques.getSource());
            System.out.println("----------------------");
            // Displaying Sections: to help complete Scenario 3
            for (Section sec : ques.getSections()) {
                System.out.println(sec.getTitle());

                if (sec.getDescription() != null) {
                    System.out.println((String) sec.getDescription());
                }

                System.out.println();
                System.out.println("--------------------");
            }

            for (Solution sol : ques.getSolutions()) { //for each solution in question, print out their info to test if it works
                System.out.println("Solution Username: " + sol.getUsername());
                System.out.println("Solution Content: " + sol.getContent());
                System.out.println("Solution Language: " + sol.getLanguage());
                System.out.println("Solution Difficulty: " + sol.getDifficulty());
                System.out.println("Solution Image: " + sol.getImage());
                System.out.println("Solution Rating: " + sol.getRating());
                System.out.println("----------------------");

                System.err.println("Solution Comments: ");
                for (Comment comment : sol.getComments()) { //for each comment in solution, print out their info to test if it works
                    System.out.println("Comment Username: " + comment.getUsername());
                    System.out.println("Comment Content: " + comment.getContent());
                    System.out.println("Comment Rating: " + comment.getUpvotes()); //maybe change this to rating instead of upvotes/downvotes?
                    System.out.println("----------------------");
                }
            }

            System.out.println("Question Comments: ");
            for (Comment comment : ques.getComments()) { //for each comment in question, print out their info to test if it works
                System.out.println("Comment Username: " + comment.getUsername());
                System.out.println("Comment Content: " + comment.getContent());
                System.out.println("Comment Upvotes: " + comment.getUpvotes());
                System.out.println("Comment Downvotes: " + comment.getDownvotes());
                System.out.println("Comment Rating: " + comment.getRating());
                System.out.println("----------------------");
            }

        }

    }

    /**
     * Reads from the list of challenges pulled by DailyChallenges
     *
     * @return An ArrayList of ChallengeList objects
     */
    public static ArrayList<ChallengeList> getChallengeList() {
        return ChallengeList.getChallengeList();
    }

    /**
     * Reads the list of single task
     *
     * @return An ArrayList of TaskLisk objects
     */
    public static ArrayList<TaskList> getTaskList() {
        ArrayList<TaskList> tasks = new ArrayList<>();
        tasks.add(new TaskList("Add a comment", true));
        tasks.add(new TaskList("Search for a question", true));
        return tasks;
    }

}
