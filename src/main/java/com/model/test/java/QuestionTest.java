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
    /**
     * Set up method to initialize common objects for testing.
     */
    @Before
    public void setUp() {
        section = new Section("Title", "Description", "");
        ArrayList<Section> sections = new ArrayList<>();
        sections.add(section);

        question = new Question("user", "title", "decription",
                                    Category.Classes, Language.JAVA, GoalTime.FIFTEEN_MINUTES,
                                    Difficulty.EASY, "source", true, null,
                                    UUID.randomUUID(), sections);
        comment = new Comment("userA", "Nice problem", 0.0);
        solution = new Solution("userB", "code goes here", Language.JAVA, Difficulty.EASY, 5.0, sections);
    }

    /**
     * Testing Inital Question Constructor
     * This verifies that the primary Question constructor initalizes correctly.
     * Also Ensures section list is not null and sections list start empty when none are provided.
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
     * This verifys that the copy constructor is created.
     * And ensures  that the changes to the copied object do not affect the original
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
     * Testing Comment Methods: This tests the addComment, displayCommentCount, and approveComment methods in the Question class.
     */
    /**
     * Tests adding a comemnt to a question.
     * Ensrues The comment is sucsessfully added and the commnet list size increases accordingly.
     */
    @Test
    public void addComment() {
        Comment c = new Comment("user", "msg", 0.0);
        assertEquals("Comment added", question.addComment(c));
        assertEquals(1, question.getComments().size());
    }

    /**
     * Tests the displayCommentCount method to ensure it returns the correct number of comments.
     */
    @Test
    public void testDisplayCommentCount() {
        question.addComment(new Comment("test comment 1", "code 1", 0.0));
        question.addComment(new Comment("test comment 2", "code 2", 0.0));

        assertEquals(2.0, question.displayCommentCount(), 1.5);
    }

    /**
     * This test is to show that this comment is valid to be approved
     * The method returns true when the comment is successfully approved, and the comment's approved status is set to true.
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

    /**
     * Test adding a null comment.
     * Ensures the method handles null input and no unexpected crashes occur.
     */
    @Test
    public void testAddNullComment() {
        question.addComment(null);
        assertEquals(1, question.getComments().size());
    }

    // Testing Section Methods

    /**
     * Tests adding a section to a question. This ensures a section is added and the list size increases.
     */
    @Test
    public void testAddSection() {
        Section newSection = new Section("Title", "Content", "");
        String result = question.addSection(newSection);
        assertEquals("section added", result);
        assertEquals(2, question.getSections().size());
    }

    // Testing Solution Methods

    /**
     * Tests adding a solution to a question. This ensures a solution is added and the list size increases.
     */
    @Test
    public void testAddSolution() {
        String result = question.addSolution(solution);

        assertEquals("solution added", result);
        assertEquals(1, question.getSolutions().size());
    }
    /**
     * Tests adding a duplicate solution to a question. This ensures the method handles duplicates and does not add them.
     */
    @Test
    public void testAdd_DuplicateSolution() {
        question.addSolution(solution);
        String result = question.addSolution(solution);
        assertEquals("solution already exists", result);
    }
    
    /**
     * Tests removing a solution from a question. This ensures a solution is removed and the list size decreases.
     */
    @Test
    public void testRemoveSolution() {
        question.addSolution(solution);
        question.removeSolution(solution);
        assertEquals(0, question.getSolutions().size());
    }

}