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
    
    /**
     * Load an image from a Url
     * @param imgUrl The path to the section image
     */
    public void readImg(String imgUrl) {
        this.imgUrl = imgUrl;
    }


}
