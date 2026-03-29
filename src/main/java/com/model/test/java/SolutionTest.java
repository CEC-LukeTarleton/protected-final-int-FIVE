package com.model.test.java;

import java.time.LocalDate;
import org.junit.test;

import com.model.*;

import java.util.ArrayList;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * Solution Class Test by: Oluwanifemi Maiorano
 */
public class SolutionTest {

    private Solution solution;
    private Solution solution1;

    @Before
    public void setUp() {
        ArrayList<Section> sections = new ArrayList<>();
        ArrayList<Section> sections1 = new ArrayList<>();
        sections.add(new Section("Section 1", "Content of section 1", null));
        solution = new Solution("This is a solution", "jmoney", Language.JAVA, Difficulty.EASY, 10.0, sections);

        sections1.add(new Section("Section 2", "Content of section 2", null));
        solution1 = new Solution("This is another solution.", "nifemi", Language.PYTHON, Difficulty.CHALLENGING, 20.0, sections1);

        ArrayList<Comment> comment = new ArrayList<>();

        comment.add(new Comment("heyhey", "this is a comment", 0));
        solution.addComment(comment.get(0));

        ArrayList<Comment> comment1 = new ArrayList<>();

        comment1.add(new Comment("nifemi", "this is another comment", 0));
        solution1.addComment(comment1.get(0));



    }

    @Test
    public void testSolutionUsername() {
        assertEquals("jmoney", solution.getUsername());
        assertEquals("nifemi", solution1.getUsername());
    }

    @Test
    public void testSolutionContent() {
        assertEquals("This is a solution", solution.getContent());
        assertEquals("This is another solution.", solution1.getContent());
    }

    @Test 
    public void testSolutionLanguage() {
        assertEquals(Language.JAVA, solution.getLanguage());
        assertEquals(Language.PYTHON, solution1.getLanguage());
    }

    @Test
    public void testSolutionDiff() {
        assertEquals(Difficulty.EASY, solution.getDifficulty());
        assertEquals(Difficulty.CHALLENGING, solution1.getDifficulty());
    }
    @Test

    public void testSolutionRating() {
        assertEquals(10.0, solution.getRating(), 0.001); //for some reason have to do this to compare doubles, no idea y
        assertEquals(20.0, solution1.getRating(), 0.001);
    }

//--Solution Section Testing below

    @Test
    public void testSolutionSectionsTitle() {
        assertEquals("Section 1", solution.getSections().get(0).getTitle());
        assertEquals("Section 2", solution1.getSections().get(0).getTitle());
    }

    @Test
    public void testSolutionSectionDescription() {
        assertEquals("Content of section 1", solution.getSections().get(0).getDescription());
        assertEquals("Content of section 2", solution1.getSections().get(0).getDescription());
    }

    @Test
    public void testAddSection() {

        solution.addSection(new Section("Section 3", "Content of section 3", null));
        assertTrue(solution.getSections().contains("Section 3"));
    }

//--Comment Testing Below

    @Test
    public void testSolutionCommentContent() {
        assertEquals("this is a comment", solution.getComments().get(0).getContent());
        assertEquals("this is another comment", solution1.getComments().get(0).getContent());
    }

     @Test
    public void testSolutionCommentUsername() {
        assertEquals("heyhey", solution.getComments().get(0).getUsername());
        assertEquals("nifemi", solution1.getComments().get(0).getUsername());
    }


}
