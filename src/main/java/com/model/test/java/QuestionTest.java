package com.model.test.java;

import java.util.ArrayList;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import com.model.Category;
import com.model.Comment;
import com.model.Course;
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
    private ArrayList<Section> sections;

    @Test
    public void testTesting() {
        assertTrue(true);
    }

    @Before
    public void setUp() {
        sections = new ArrayList<>();
        question = new Question(
            "D5", "Sum", "Find two numbers...",
            Category.Algorithms, Language.JAVA, GoalTime.FIVE_MINUTES,
            Difficulty.EASY, "LeetCode", true,Course.CSCE145,
            UUID.randomUUID(), sections
        );
    }

    @Test
    public void addComment() {
        Comment c = new Comment("user", "msg", 0.0);
        assertEquals("Comment added", question.addComment(c));
        assertEquals(1, question.getComments().size());
    }

    @Test
    public void testAddSolution() {
        ArrayList<Section> sectionsList = new ArrayList<>();
        Solution s = new Solution("code", "codeContent", Language.JAVA, Difficulty.EASY, 5.0, sectionsList);
        question.addSolution(s);
        assertEquals("solution already exists", question.addSolution(s));
    }

    @Test
    public void testAddSection() {
        Section sec = new Section("Title", "Content", "");
        assertEquals("section added", question.addSection(sec));
        
    }

    @Test
    public void testDisplayCommentCount() {
        question.addComment(new Comment("test comment 1", "code 1", 0.0));
        question.addComment(new Comment("test comment 2", "code 2", 0.0));

        assertEquals(2.0, question.displayCommentCount(), 1.5);
    }

    @Test

    public void EmptyListReturns() {
        assertNotNull(question.getComments());
    }
}