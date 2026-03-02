package com.techhelp;

import java.util.ArrayList;

public class Section {
    // Attributes
    private String title;
    private String description;
    private String imgUrl;

    // Methods
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Section> getSection() {
        return null;
    }

    public void displaySection() {
        System.err.println("Section: " + title);
        System.err.println(description);
    }
    
    
    public void readImg(String imgUrl) {
    }


}
