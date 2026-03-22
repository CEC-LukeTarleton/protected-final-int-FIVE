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

        //Add 2 Solutions to Question

        ArrayList<Section> sections1 = new ArrayList<>();
        Section TimeComp = new Section("Time Complexity: O2", null, null);
        sections1.add(TimeComp);
        
        Section Code = new Section ("Solution1.JAVAFILE", null, null);
        sections1.add(Code);


        queApp.displayAllQuestions();

        currentQuestion = queApp.selectQuestion(6);
        
        queApp.displayAllSolutions(currentQuestion);

        queApp.addSolution(currentQuestion, currentUser.getUsername(), 
        "Idea is to keep track of each sum in a HashMap.\n" + //
                        "If: currentPrefixSum - previousPrefixSum = k\n" + //
                        "Then: previousPrefixSum = currentPrefixSum - k\n" + //
                        "So while iterating:\n" + //
                        "● Keep track of prefix sum.\n" + //
                        "● Store the first occurrence of each prefix sum in a HashMap.\n" + //
                        "● If (prefixSum - k) exists in the map → we found a valid subarray.\n" + //
                        "Why store the first occurrence?\n" + //
                        "Because we want the longest subarray.", 
                        Language.JAVA, Difficulty.HARD, null);

        queApp.displayAllSolutions(currentQuestion);

        queApp.removeSolution(currentQuestion, new Solution(currentQuestion.getSolutions().get(0).getContent(), currentQuestion.getSolutions().get(0).getUsername(), currentQuestion.getSolutions().get(0).getLanguage(), currentQuestion.getSolutions().get(0).getDifficulty(), currentQuestion.getSolutions().get(0).getRating(), currentQuestion.getSolutions().get(0).getSections()));




    }

    public void scenario4() {
        //Jimmy logs into the system
        currentUser = queApp.loginAccount("daguyz", "friedcatfish");

        if (currentUser != null) {
            //Jimmy notices his  8 day streak
            System.out.println("Welcome, " + currentUser.getUsername() + "!");
            System.out.println("Your current daily streak:  " + queApp.getStreakCount());

            //System presents Jimmy with a daily challenge
            System.out.println("\nDaily Challenge: Longest Subarray with given Sum");
            currentQuestion = queApp.findQuestionByTitle("Longest Subarray with given Sum").get(0);

            //Jimmy clicks on the question and reviews solutions
            queApp.viewQuestion(currentQuestion);
            queApp.displayAllSolutions(currentQuestion);

            //Jimmy gets confused and writes a comment on the second soltuion
            Solution secondSol = currentQuestion.getSolutions().get(1);

            //The comment shows his name, current date, and question
            Comment jimmyComment = new Comment(currentUser.getUsername(), "I am confused about the time complexity, please help.", 0.0);
            secondSol.addComment(jimmyComment);
            System.out.println("\nComment added by: " + jimmyComment.getUsername());

            

        }
    }

    public static void main(String[] args) {
        QuestionUI questionUI = new QuestionUI();
        questionUI.run();

    }
}
