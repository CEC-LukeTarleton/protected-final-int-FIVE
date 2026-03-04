package com.model;

public class Section {
    // Attributes
    private String username;
    private String sectionName;
    private String content;
    private String imgUrl;

    // Methods
    public String getTitle() {
        return sectionName;
    }

    public String getDescription() {
        return sectionName;
    }

    public void displaySection() {
        System.err.println("Section: " + sectionName + " by " + username);
        System.err.println(content);
    }
    
    /**
     * Load an image from a Url
     * @param imgUrl The path to the section image
     */
    public void readImg(String imgUrl) {
        this.imgUrl = imgUrl;
    }


}
