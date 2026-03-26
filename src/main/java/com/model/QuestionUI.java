package com.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class QuestionUI {

    private QuestionApplication queApp;
    private Question currentQuestion; // need this to track the current question.
    private User currentUser;

    QuestionUI() {
        queApp = new QuestionApplication();
    }

    public void run() {
        scenario1();
        scenario2();
        scenario3();
        scenario4();
    }

    public void scenario1() {
        //Sally attemps to create an account named sully, but here brother has the same username as her--SparrowFam.
        queApp.mkAccount("SparrowFam", "sallyiscool", LocalDate.of(2006, 8, 1), "sallysparrow@gmail.com", Roles.EDITOR);

    }

    public void scenario2() {
        //Sally changes her credentials such that they do not match her brothers, creates a editor account, and proceeds to validly login.
        queApp.mkAccount("SallySparrow", "sallyiscool", LocalDate.of(2006, 8, 1), "sallysparrow@gmail.com", Roles.EDITOR);
        currentUser = queApp.loginAccount("SallySparrow", "sallyiscool");
        System.out.println(currentUser.getUsername() + " has successfully logged in!");
        queApp.displayAllQuestions();

    }

    public void scenario3() {
        //Sally wants to create a question and add 2 solutions
        ArrayList<Section> sections = new ArrayList<>();
        Section Example1 = new Section("Example 1:",
                "Input: nums = [1 -1 5 -2 3], k = 3\nOutput: 4\nExplanation: The subarray [1, -1, 5, -2] sums to 3 and has length 4.", null);

        //Hardcode Sections.       
        sections.add(Example1);

        Section Example2 = new Section("Example 2:",
                "Input: nums = [-2, -1, 2, 1], k = 3\nOutput: 2", null);
        sections.add(Example2);

        Section followUp3 = new Section("Follow Up Question:",
                "What is your time complexity?\nCan you find a way to make your algorithm faster?", null);
        sections.add(followUp3);

        //Creation of Question
        currentQuestion = queApp.addQuestion(currentUser, "Longest Subarray with given Sum",
                "Given an integer array sum , return the length of the longest contingious subarray whose total equals k.",
                Category.Algorithms,
                Language.CPLUSPLUS,
                Difficulty.CHALLENGING,
                GoalTime.FIFTEEN_MINUTES, false, "me", Course.CSCE145, sections);

        currentQuestion = queApp.selectQuestion(6);

        if (currentQuestion == null) {
            System.out.println("Question not found.");
            return;
        }
        //Add 2 Solutions to Question
        ArrayList<Section> sections1 = new ArrayList<>();
        Section TimeComp = new Section("Time Complexity: O(n2)", null, null);
        sections1.add(TimeComp);

        Section Code = new Section("Solution1.CPLUSPLUS", null, null);
        sections1.add(Code);

        queApp.addSolution(currentQuestion, currentUser.getUsername(), "Try every possible subarray and compute its sum.",
                Language.CPLUSPLUS, Difficulty.EASY, sections1);

        ArrayList<Section> sections2 = new ArrayList<>();

        Section TimeComp2 = new Section("Time Complexity: O(n)", null, null);
        sections2.add(TimeComp2);

        Section Code2 = new Section("Solution2.JAVAFILE", null, null);
        sections2.add(Code2);


        queApp.addSolution(currentQuestion, currentUser.getUsername(),
                "Idea is to keep track of each sum in a HashMap.\n"
                + //
                "If: currentPrefixSum - previousPrefixSum = k\n"
                + //
                "Then: previousPrefixSum = currentPrefixSum - k\n"
                + //
                "So while iterating:\n"
                + //
                "● Keep track of prefix sum.\n"
                + //
                "● Store the first occurrence of each prefix sum in a HashMap.\n"
                + //
                "● If (prefixSum - k) exists in the map → we found a valid subarray.\n"
                + //
                "Why store the first occurrence?\n"
                + "Because we want the longest subarray.",
                Language.JAVA, Difficulty.HARD, sections2);

        queApp.displayAllQuestions();
        queApp.displayAllSolutions(currentQuestion);

    }

    public void scenario4() {
        //Jimmy logs into the system
        currentUser = queApp.loginAccount("JimmyBauer", "jimmybuckets");

        if (currentUser != null) {
            //Jimmy notices his 8 day streak
            System.out.println("Welcome, " + currentUser.getUsername() + "!");
            System.out.println("Your current daily streak:  " + currentUser.getStreak());

            //System presents Jimmy with a daily challenge
            System.out.println("\nDaily Challenge: Longest Subarray with given Sum");
            currentQuestion = queApp.findQuestionByTitle("Longest Subarray with given Sum").get(0);

            //Jimmy clicks on the question and reviews solutions
            queApp.viewQuestion(currentQuestion);
            queApp.displayAllSolutions(currentQuestion);
    
            // queApp
            // .commentOnSolution(content, user);

            //Jimmy's lost and confused, writes a question in the form of a comment on the second
            if (currentQuestion.getSolutions().size() >= 2) {

                String commentText = "I don't understand how this works. Can someone explain it?";

                System.out.println("\nAdding a comment to Solution 2...");
                
                // Add Comment to question:
                queApp.addComment(currentQuestion, currentUser.getUsername(), commentText, 3.0);

                // Displaying Comment Info:
                System.out.println("User: " + currentUser.getUsername());
                System.out.println("Date:" + LocalDate.now());
                System.out.println("Comment: " + currentUser.getUsername());
                // Writing the question to the .txt file
                try {
                    java.io.FileWriter writer = new java.io.FileWriter("jimmy_review.txt");

                    writer.write("Daily Challenge Review");
                    writer.write("Title: " + currentQuestion.getTitle() + "\n");
                    writer.write("Author: " + currentQuestion.getUsername());

                    writer.write("Descrpition:\n");
                    writer.write(currentQuestion.getDescription() + "\n\n");

                    writer.write("Solutions\n");

                    int index = 1;
                    for (Solution sol :currentQuestion.getSolutions()) {
                        writer.write("Solution " + index + ":\n");
                        writer.write("By: " + sol.getUsername() + "\n");
                        writer.write("Content: " + sol.getContent() + "\n\n");
                    }

                    writer.close();
                    System.out.println("\nQuestion file has been written.");
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Searching for Binary Search Tree
                System.out.println("Search: Binary Search Tree");

                ArrayList<Question> BSTquestions = queApp.findQuestionByTitle("Binary Search Tree");
                System.out.println("\nFound " + BSTquestions.size() + "questions:\n");

                int index = 1;
                for (Question q: BSTquestions) {
                    System.out.println(index + ". " +q.getTitle());
                    q.displaySummary(index);
                    System.out.println("---------------");
                    index ++;
                }
                // Jimmy completes dailyTask and the streak increases
                queApp.completeDailyTask();
                
                //Logout
                queApp.logout();
                System.out.println("\nJimmy logs out.");
            }
        }
    }
<<<<<<< Updated upstream
=======
    
>>>>>>> Stashed changes

    public static void main(String[] args) {
        QuestionUI questionUI = new QuestionUI();
        questionUI.run();
    }
}
