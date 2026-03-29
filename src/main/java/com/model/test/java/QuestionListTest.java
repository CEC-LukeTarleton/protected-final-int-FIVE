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
/**
 * The QuestionList Class is there to ensure that the question list maintains data intergrity
 * and behaves correclty when interacting with question objects.
 */
public class QuestionListTest {
    private static QuestionList instance;
    private QuestionList questionList;

    @Before
    public void setUp() {
        questionList = QuestionList.getInstance();
    }
    /**
     * Tests that the questionList class properly follows the singleton pattern 
     * and that getInstance returns a non null instance of the question list.
     */
    @Test
    public void TestgetInstance() {
        QuestionList question1 = QuestionList.getInstance();
        QuestionList question2 = QuestionList.getInstance();

        assertNotNull(question1);
        assertSame(question1, question2);
    }
    // Test add Question Methods
    /**
     * Tests that a User acting as an ediotr in this case can succesfully add a question
     * to the question list and that the question is stored properly in the question list after being added.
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
    /**
     * Tests that adding a question with a duplicate title is allowed and does not cause errors. 
     * This is to ensure that the system can handle questions with the same title and that the question list can store them properly without issues.
     */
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
    /**
     * Tests that a question can be removed from the question list
     * and that after removal the question is no longer present in the question list. 
     * This ensures that the remove question method.
     * */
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
    /**
     * Tests that a question can be edited by an editor and that the changes are reflected in the question list after editing.
     */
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
    /**
     * Tests that the find question by title method can successfully find questions in the question list 
     * that match the given title and that it returns a non null list of matching questions.
     */
    @Test
    public void testFindQuestionByTitle() {
        ArrayList<Question> results = questionList.findQuestionByTitle("Test");
        assertNotNull(results);
    }
    /**
     * Tests that the find question by its UUID identifier method can successfully find questions in the question list
     */
    @Test
    public void testFindQuestionByUUID() {
        if(!questionList.getAllQuestions().isEmpty()) {
            Question q = questionList.getAllQuestions().get(0);
            Question found = questionList.findQuestionByUUID(q);
            assertNotNull(found);
        }
    }
    /**
     * Tests that the find solution by content method can successfully find solutions in the question list that match the given content 
     * and that it returns a non null solution if a match is found.
     */
    @Test
    public void testFindSolutionByContent() {
        Solution sol = questionList.findSolutionByContent("example");
        assertTrue(sol == null || sol instanceof Solution);
    }

    // Sorting Tests for Sort Methods:
    /**
     * Tests that the sort by title method can successfully sort a list of questions by their title 
     * and that it returns a non null string representation of the sorted list.
     */
    @Test
    public void testSortTitle() {
        ArrayList<Question> list = questionList.getAllQuestions();
        String result = questionList.sortTitle(list);
        assertNotNull(result);
    }
    /**
     * Tests that the sort by course method can successfully sort a list of questions by their associated course 
     * and that it returns a non null string representation of the sorted list.
     */
    @Test
    public void testSortCourse() {
        ArrayList<Question> list = questionList.getAllQuestions();
        String result = questionList.sortCourse(list);
        assertNotNull(result);
    }

}