package com.model;

import java.util.ArrayList;
import java.util.Random;

public class DailyChallenge {
    private int currentStreak = 8;
    private int dailyStreak;
    private static DailyChallenge instance;
    private ArrayList<ChallengeList> challenges;
    private ChallengeList todayChallenge;
    /**
    private static dailyTask instance;
    private ArrayList<TaskList> task;
    */

    private DailyChallenge() {
        challenges = DataLoader.getChallengeList();
    }

    public static DailyChallenge getInstance() {
        if (instance == null) {
            instance = new DailyChallenge(); //if instance is null, initialize witin DailyChallenge constructor
        }
        return instance;
    }
    
    public ArrayList<ChallengeList> getChallengeList() {
        return this.challenges;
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
    // Get Daily Challenge Methods
    public ArrayList<ChallengeList> getDailyChallenges() {
        ArrayList<ChallengeList> daily = new ArrayList<>();

        for(ChallengeList challenge : challenges) {
            if(Challenge.isDaily()) {
                daily.add(Challenge);
            }
        }

        return daily;
    }

    public ChallengeList getRandomDailyChallenge() {
        ArrayList<ChallengeList daily = getDailyChallenges();

        Random rand = new Random();
        return daily.get(rand.nextInt(daily.size()));
    }
    
    public void setTodayChallenge() {
        todayChallenge = getRandomDailyChallenge();
    }
    public ChallengeList getTodayChallenge() {
        return todayChallenge;
    }

}
