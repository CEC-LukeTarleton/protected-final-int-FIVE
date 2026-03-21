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

    public boolean isDaily() {
        return isDaily;
    }
}