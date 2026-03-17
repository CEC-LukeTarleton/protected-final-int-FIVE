package com.model;

public class Section {
    // Attributes
    private String username;
    private String sectionName;
    private String content;
    private String imgUrl;

    /**
     * Gtes the title of the section
     * @return The section name
     */
    public String getTitle() {
        return sectionName;
    }

    /**
     * Gets the description of the section
     * @return The text content
     */
    public String getDescription() {
        return content;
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
