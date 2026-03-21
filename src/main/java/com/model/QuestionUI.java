package com.model;

import java.time.LocalDate;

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
    }

    public void scenario1() {
        //Sally attemps to create an account named sully, but here brother has the same username as her--SparrowFam.
        queApp.mkAccount("SparrowFam", "sallyiscool", LocalDate.of(2006, 8, 1), "sallysparrow@gmail.com", Roles.EDITOR);

    }

    public void scenario2() {
        //Sally changes her credentials such that they do not match her brothers, creates a Publisher account, and proceeds to validly login.
        queApp.mkAccount("SallySparrow", "sallyiscool", LocalDate.of(2006, 8, 1), "sallysparrow@gmail.com", Roles.USER);
        currentUser = queApp.loginAccount("SallySparrow", "sallyiscool");
       
        

    }

    public void scenario3() {
        //Sally wants to create a question and add 2 solutions
        queApp.addQuestion(currentUser, "random", "test", Category.Algorithms, Language.CPLUSPLUS, 
        Difficulty.CHALLENGING, GoalTime.FIFTEEN_MINUTES, false, "me", Course.CSCE145);
    }

    public void scenario4() {
        //Jimmy logs into the system
        currentUser = queApp.loginAccount("jimmybuckets", "jimmy2005");

        if (currentUser != null) {
            //Jimmy notices his  8 day streak
            System.out.println("Welcome, "   + currentUser.getUsername() + "!");
            System.out.println("Your current daily streak:  " + queApp.getStreakCount());
        }
    }

    public static void main(String[] args) {
        QuestionUI questionUI = new QuestionUI();
        questionUI.run();

    }
}
