package com.model;

import java.util.ArrayList;
import java.util.Random;
    /**
     * The Daily Challenge Class manages selcting daily challenges 
     * and tracking the users streak progress.
     */
public class DailyChallenge {
    private static DailyChallenge instance;
    private ArrayList<ChallengeList> challenges;
    private ChallengeList todayChallenge;
    private int currentStreak;
    /**
     * Daily Challenge consturctor intializing the challenge list using DataLoader
     */
    private DailyChallenge() {
        challenges = DataLoader.getChallengeList(); //is challengeList supposed to be a file ?
    }
    /**
     * returns instance of Daily Challenge. If no instance exstis then one is created.
     * @return retursn type instance of DailyChallenge
     */
    public static DailyChallenge getInstance() {
        if (instance == null) {
            instance = new DailyChallenge(); //if instance is null, initialize witin DailyChallenge constructor
        }
        return instance;
    }
    /**
     * Gets all challenges in challengeList
     * @return type Arraylist of ChallengeList
     */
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
    /**
     * Gets the daily challenges
     * @return the daily challenge based on a list of challegnes
     */
    public ArrayList<ChallengeList> getDailyChallenges() {
        ArrayList<ChallengeList> daily = new ArrayList<>();

        for(ChallengeList challenge : challenges) {
            if(challenge.isDaily()) {
                daily.add(challenge);
            }
        }

        return daily;
    }
    /**
     * Gets a radnom daily challenge pulled from a challengeList
     * @return Type ChallengeList which is a random challenge form that list
     */
    public ChallengeList getRandomDailyChallenge() {
        ArrayList<ChallengeList> daily = getDailyChallenges();

        Random rand = new Random();
        return daily.get(rand.nextInt(daily.size()));
    }
    /**
     * Sets the challenge selcted from the random daily challenge
     */
    public void setTodayChallenge() {
        todayChallenge = getRandomDailyChallenge();
    }
    /**
     * returns todays challenge as deterimined by getting a random daily challenge
     * @return
     */
    public ChallengeList getTodayChallenge() {
        return todayChallenge;
    }

}
