package com.model;

import java.util.ArrayList;

public class DailyChallenge {
    private int currentStreak = 8;
    private int dailyStreak;
    private static DailyChallenge instance;
    private ArrayList<ChallengeList> challenge;
    /**
    private static dailyTask instance;
    private ArrayList<TaskList> task;
    */

    private DailyChallenge() {
        ChallengeList = DataLoader.getChallengeList();
    }

    public static DailyChallenge getInstance() {
        if (instance == null) {
            instance = new DailyChallenge(); //if instance is null, initialize witin DailyChallenge constructor
        }
        return instance;
    }
    
    public ArrayList<ChallengeList> getChallengeList() {
        return this.challenge;
    }

    /**
     * Gets the current number the user has consecutively completed a daily task in the app
     * @return The current streak count
     */
    public int getStreak() {
        return currentStreak;
    }

    /**
     * Incremnts the users streak by one
     */
    public void incrementStreak() {
        this.currentStreak++;
    }

    public void displayDailyChallenge() {
        for (ChallengeList challenge : challenges) {
            System.out.println(challenge);
        }
    }
    
}
