package com.model.test.java;

import java.util.ArrayList;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import com.model.Category;
import com.model.Comment;
import com.model.Difficulty;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.model.Section;
import com.model.Solution;

/**
 * Question Class Test
 * by: Austin Harrelson
 */
public class QuestionTest {

    private Question question;
    private Comment comment;
    private Solution solution;
    private Section section;

    @Before
    public void setUp() {
        section = new Section("Title", "Description", "");
        ArrayList<Section> sections = new ArrayList<>();
        sections.add(section);

        question = new Question(question);

        comment = new Comment("userA", "Nice problem", 0.0);
        solution = new Solution("userB", "code goes here", Language.JAVA, Difficulty.EASY, 5.0, sections);
    }

    /**
     * Testing Inital Question Constructor
     */
    @Test
    public void Question() {
        Question q = new Question("user", "title", "decription", 
                                    Category.Classes, Language.JAVA, GoalTime.FIFTEEN_MINUTES, 
                                    Difficulty.EASY, "source", true, null, 
                                    UUID.randomUUID(), null);

        assertNotNull(q.getSections());
        assertEquals(0, q.getSections().size());
    }

    /**
     * Testing Copy Question Constructor
     */
    @Test
    public void testCopyQuestionConstructor() {
        question.addComment(comment);
        question.addSection(section);
        question.addSolution(solution);

        Question copy = new Question(question);

        copy.getComments().add(new Comment("newuserX", "new comment", 2.0));

        assertNotEquals(copy.getComments().size(), question.getComments().size());
    }

    /**
     * Testing Comment Methods
     */
    @Test
    public void addComment() {
        Comment c = new Comment("user", "msg", 0.0);
        assertEquals("Comment added", question.addComment(c));
        assertEquals(1, question.getComments().size());
    }


    @Test
    public void testDisplayCommentCount() {
        question.addComment(new Comment("test comment 1", "code 1", 0.0));
        question.addComment(new Comment("test comment 2", "code 2", 0.0));

        assertEquals(2.0, question.displayCommentCount(), 1.5);
    }

    /**
     * This test is to show that this comment is valid to be approved
     */
    @Test
    public void testApproveComment() {
        question.addComment(comment);

        boolean result = question.approveComment(1);

        assertTrue(result);
    }

    /**
     * This test is to test if approve comment is invalid
     */
    @Test
    public void test_invalid_ApproveComment() {
        question.addComment(comment);

        boolean result = question.approveComment(1);

        assertTrue(result);
    }

    @Test
    public void testAddNullComment() {
        question.addComment(null);
        assertEquals(1, question.getComments().size());
    }

    /**
     * Testing Section Methods
     */
    @Test
    public void testAddSection() {
        Section newSection = new Section("Title", "Content", "");
        
        String result = question.addSection(newSection);

        assertEquals("section added", result);
        assertEquals(2, question.getSections().size());
    }

    /**
     * Testing Solution Methods
     */
    @Test
    public void testAddSolution() {
        String result = question.addSolution(solution);

        assertEquals("solution added", result);
        assertEquals(1, question.getSolutions().size());
    }

    @Test
    public void testAdd_DuplicateSolution() {
        question.addSolution(solution);

        String result = question.addSolution(solution);

        assertEquals("solution already exists", result);
    }
    
    @Test
    public void testRemoveSolution() {
        question.addSolution(solution);
        question.removeSolution(solution);
        assertEquals(0, question.getSolutions().size());
    }

}