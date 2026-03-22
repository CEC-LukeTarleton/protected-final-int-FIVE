package com.model;

import java.util.ArrayList;

public class ChallengeList {
    private String name;
    private String type;
    private boolean isDaily;

    public ChallengeList(String name, String type, boolean isDaily) {
        this.name = name;
        this.type = type;
        this.isDaily = isDaily;
    }

    public static ArrayList<ChallengeList> getChallengeList() {

        ArrayList<ChallengeList> challengeLists = new ArrayList<>();
        challengeLists.add(new ChallengeList("Two Sum", "Daily", true));
        challengeLists.add(new ChallengeList("Binary Searh", "Weekly", false));

        return challengeLists;
        
    }

    public boolean isDaily() {
        return isDaily;
    }
}