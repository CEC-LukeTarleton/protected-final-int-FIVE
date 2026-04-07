package com.model;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import org.junit.Test;

/**
 * Class to test Section class 
 * @author Marshall Pitts
 */

public class SectionTest {

    /**
     * Tests the Section constructor with title, content, and image
     */
    @Test
    public void testSectionConstructorNormal() {
        Section section = new Section("Example 1", "Input: nums = [1, 2]", "img.png");
        assertEquals("Example 1", section.getTitle());
        assertEquals("Input: nums = [1, 2]", section.getDescription());
        assertEquals("img.png", section.getImgUrl());
    }

    /**
     * Tests if the section class has a null image for sections with only text
     */
    @Test
    public void testSectionWithNullImage() {
        Section section = new Section("Follow Up", "Complexity analysis", null);
        assertNull(section.getImgUrl());
    }
    
    /**
     * Test case for empty strings
     */
    @Test
    public void testSectionEmptyStrintgs() {
        Section section = new Section("", "", "");
        assertEquals("", section.getTitle());
    }
}
