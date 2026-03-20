package com.model;

import java.util.ArrayList;

public class DailyChallenge {
    private int currentStreak = 8;
    private int dailyStreak;
    private static dailyChallenge instance;
    private ArrayList<ChallengeList> challenge;
    private static dailyTask instance;
    private ArrayList<TaskList> task;

    private String ChallengeList() {
        challengeList = DataLoader.getChallengeList();
    }

    public ArrayList<ChallengeList> getChallengeList() {
        return this.ChallengeList;
    }
    
}
