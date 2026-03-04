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
        return description;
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
