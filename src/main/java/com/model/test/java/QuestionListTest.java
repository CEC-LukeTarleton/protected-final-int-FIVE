package com.model.test.java;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import com.model.Category;
import com.model.Course;
import com.model.Difficulty;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.model.QuestionList;
import com.model.Section;
import com.model.User;
import com.model.Solution;

/**
 * QuestionList Class Test
 * by: Austin Harrelson
 */

public class QuestionListTest {
    private static QuestionList instance;
    private QuestionList questionList;

    @Before
    public void setUp() {
        questionList = QuestionList.getInstance();
    }

    @Test
    public void TestgetInstance() {
        QuestionList question1 = QuestionList.getInstance();
        QuestionList question2 = QuestionList.getInstance();

        assertNotNull(question1);
        assertSame(question1, question2);
    }
    // Test add Question Methods
    /**
     * Test addQuestion Editor
     */
    @Test
    public void TestAddQuestionAsEditor() {
        User editor = new User();

        int previousSize = questionList.getAllQuestions().size();

        Question q = questionList.addQuestion(editor, "Test title", "description",
                                Category.Other, Language.JAVA, Difficulty.CHALLENGING,
                                GoalTime.TEN_MINUTES, true, "Source",
                                Course.CSCE145, new ArrayList<Section>());
        assertNotNull(q);
        assertEquals(previousSize + 1, questionList.getAllQuestions().size());
    }
    @Test
    public void testAddDuplicateQuestionTitle() {
        User editor = new User();

        int previousSize = questionList.getAllQuestions().size();

        questionList.addQuestion(editor, "Duplicate title", "description",
                                Category.Algorithms, Language.JAVA, Difficulty.EASY,
                                GoalTime.FIFTEEN_MINUTES, true, "Source",
                                Course.CSCE145, new ArrayList<Section>());

        Question duplicate = questionList.addQuestion(editor, "Duplicate title", "description2",
                                Category.Algorithms, Language.JAVA, Difficulty.EASY,
                                GoalTime.FIFTEEN_MINUTES, true, "Source",
                                Course.CSCE145, new ArrayList<Section>());
        
        assertNotNull(duplicate);
    }

    // Remove Questions
    @Test
public void testRemoveQuestion() {
    User editor = new User();
        Question q = questionList.addQuestion(editor, "Test Removed Question", "description",
                                Category.ForLoops, Language.PYTHON, Difficulty.HARD,
                                GoalTime.TWENTY_FIVE_PLUS_MINUTES, true, "Source",
                                Course.CSCE146, new ArrayList<Section>());

        int previousSize = questionList.getAllQuestions().size();
        questionList.removeQuestion(q, editor);
        assertEquals(previousSize - 1, questionList.getAllQuestions().size());
    }

    // Edit Question
    @Test
    public void TestEditQuestion() {
        User editor = new User();

        Question q = questionList.addQuestion(editor, "Test Edit Question", "description",
                                Category.Algorithms, Language.HTML, Difficulty.EASY,
                                GoalTime.FIVE_MINUTES, true, "Source",
                                Course.CSCE146, new ArrayList<Section>());
                        
        assertNotNull(q);

        Question Updatedq = questionList.addQuestion(editor,"Updated Title", "Updated description",
                                Category.Algorithms, Language.HTML, Difficulty.HARD,
                                GoalTime.TEN_MINUTES, true, "New Source",
                                Course.CSCE146, new ArrayList<Section>());

        // Call Edit
        boolean result = questionList.editQuestion(q, editor);
        assertTrue(result);
    }

    // Test Find Methods
    @Test
    public void testFindQuestionByTitle() {
        ArrayList<Question> results = questionList.findQuestionByTitle("Test");
        assertNotNull(results);
    }

    @Test
    public void testFindQuestionByUUID() {
        if(!questionList.getAllQuestions().isEmpty()) {
            Question q = questionList.getAllQuestions().get(0);
            Question found = questionList.findQuestionByUUID(q);
            assertNotNull(found);
        }
    }

    @Test
    public void testFindSolutionByContent() {
        Solution sol = questionList.findSolutionByContent("example");
        assertTrue(sol == null || sol instanceof Solution);
    }

    // Sorting Tests for Sort Methods:
    @Test
    public void testSortTitle() {
        ArrayList<Question> list = questionList.getAllQuestions();
        String result = questionList.sortTitle(list);
        assertNotNull(result);
    }

    @Test
    public void testSortCourse() {
        ArrayList<Question> list = questionList.getAllQuestions();
        String result = questionList.sortCourse(list);
        assertNotNull(result);
    }

}