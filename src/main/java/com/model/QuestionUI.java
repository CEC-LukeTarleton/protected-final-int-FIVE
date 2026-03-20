package com.model;
import java.time.LocalDate;

public class QuestionUI {

    private QuestionApplication queApp;
    private Question currentQuestion; // need this to track the current question.

    QuestionUI() {
        queApp = new QuestionApplication();
    }

    public void run() {
        scenario1();
        //scenario2();
    }

    public void scenario1() {
        System.out.println();

        if (queApp.loginAccount("breadPriest", "###4341") == null) {

            System.out.println("Wrong username or password entered.");
            return;

        }

        if (queApp.loginAccount("breadPriest", "###4341") != null) {
            System.out.println("breadPriest is now logged in.");
            currentQuestion = queApp.addQuestion("neif", "Easy Introduction to Adding in Java!",
                    "add two numbers together and return the result", Category.Other, Language.JAVA,
                    Difficulty.EASY,
                    GoalTime.FIVE_MINUTES, false, "Source: Me", null);

            queApp.addComment(currentQuestion, "neif", "This is a comment on the question!", 4.5);

            queApp.addSolution(currentQuestion, "neif", "This is a solution to the question!", Language.JAVA, Difficulty.EASY);

            queApp.addSection(currentQuestion, "Section!!", "This is the content of a section!", null);

        } else {
            System.out.println("Sorry, we couldn't login.");
            return;
        }

        Question q1 = queApp.addQuestion(
                "neif",
                "Find the Maximum in an Array",
                "Given an array of integers, return the largest value.",
                Category.Other,
                Language.JAVA,
                Difficulty.EASY,
                GoalTime.FIVE_MINUTES,
                false,
                "Practice",
                null
        );

        Question q2 = queApp.addQuestion(
                "neif",
                "Reverse a String",
                "Write a function that reverses a string.",
                Category.Other,
                Language.JAVA,
                Difficulty.EASY,
                GoalTime.FIVE_MINUTES,
                false,
                "Practice",
                null
        );

        queApp.addComment(q2, "breadPriest", "You can use a for loop or StringBuilder.", 4.5);
        queApp.addComment(q1, "breadPriest", "Pretty straightforward, just loop through!", 4.0);

        queApp.mkAccount("neif", "whatiwant", LocalDate.of(2005, 12, 14), "nifemi@gmail.com", "U123456789");
        queApp.logout();
        System.out.println("User has logged out.");

    }

    // public void scenario2() {
    // 	System.out.println();
    // 	if (!queApp.loginAccount("bsmith", "12345")) {
    // 		System.out.println("Sorry we couldn't login.");
    // 		return;
    // 	}
    // 	System.out.println("Bobby Smith is now logged in");
    // 	if (!queApp.payFine(5)) {
    // 		System.out.println("The fine was not successfully paid.");
    // 	}
    // 	System.out.println("Fine was successfully paid.");
    // 	if (!queApp.rateItem("The Wizard of Oz", 3)) {
    // 		System.out.println("Didn't successfully rate the 'Wizard of Oz'");
    // 	}
    // 	System.out.println("The Wizard of Oz was successfully rated.");
    //}
    public static void main(String[] args) {
        QuestionUI libraryInterface = new QuestionUI();
        libraryInterface.run();

    }
}
