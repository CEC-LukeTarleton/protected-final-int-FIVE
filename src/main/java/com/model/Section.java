package com.model;

/**
 * This class represents a segement of a coding question
 */

public class Section {
    // Attributes
    private String sectionName;
    private String content;
    private String imgUrl;

    /**
     * Makes a new Section with the title and text
     * @param sectionName The name of the section
     * @param content The explantion of the secton
     */
    public Section(String sectionName, String content, String imgUrl) {
        this.sectionName = sectionName;
        this.content = content;
        this.imgUrl = imgUrl;
    }

    /**
     * Gets the title of the section
     * @return The section name (think of this as like a header for a specific part of the question.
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
    
    /**
     * Gets the image url of the section
     * @return img url
     */
    public String getImgUrl(){  
        return imgUrl;
    }

    public void displaySection() {
        System.err.println(sectionName);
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
