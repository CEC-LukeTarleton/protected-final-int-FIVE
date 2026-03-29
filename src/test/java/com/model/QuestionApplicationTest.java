package com.model;
import com.model.*;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.BeforeEach; //red lines here, junit issues
import org.junit.Test;

/**
 * QuestionApplication Test Class
 * by: Oluwanifemi Maiorano
 */
public class QuestionApplicationTest {

    private QuestionApplication app;
    private User testUser;
    private Question testQuestion;

    @BeforeEach
    void setUp() {
        app = new QuestionApplication();

        //Test User Creation
        app.mkAccount("testUser", "password123",
                LocalDate.of(2000, 1, 1),
                "test@email.com",
                Roles.USER);

        testUser = app.loginAccount("testUser", "password123");

        //Test Question Creation
        testQuestion = app.addQuestion(
                testUser,
                "Test Question",
                "This is a test description",
                Category.Other,
                Language.JAVA,
                Difficulty.EASY,
                GoalTime.FIFTEEN_MINUTES,
                true,
                "LeetCode",
                Course.CSCE145,
                new ArrayList<>()
        );
    }


    // ACCOUNT TESTS


    @Test
    void testLoginSuccess() {
        User user = app.loginAccount("testUser", "password123");
        assertNotNull(user);
        assertEquals("testUser", user.getUsername());
    }

    @Test
    void testLoginFailure() {
        User user = app.loginAccount("wrongUser", "wrongPass");
        assertNull(user);
    }

    @Test
    void testLogout() {
        boolean result = app.logout();
        assertTrue(result);
    }

    // =========================
    // QUESTION TESTS
    // =========================

    @Test
    void testAddQuestion() {
        assertNotNull(testQuestion);
        assertEquals("Test Question", testQuestion.getTitle());
    }

    @Test
    void testSelectQuestionValid() {
        Question selected = app.selectQuestion(1);
        assertNotNull(selected);
    }

    @Test
    void testSelectQuestionInvalid() {
        Question selected = app.selectQuestion(999);
        assertNull(selected);
    }

    // =========================
    // FAVORITES TESTS
    // =========================

    @Test
    void testAddFavoriteQuestion() {
        app.addFavoriteQuestion(testQuestion);
        assertTrue(testUser.getFavoriteQuestions().contains(testQuestion));
    }

    @Test
    void testRemoveFavoriteQuestion() {
        app.addFavoriteQuestion(testQuestion);
        app.removeFavoriteQuestion(testQuestion);
        assertFalse(testUser.getFavoriteQuestions().contains(testQuestion));
    }

    // =========================
    // SEARCH TESTS
    // =========================

    @Test
    void testFindQuestionByTitle() {
        ArrayList<Question> results = app.findQuestionByTitle("Test Question");
        assertFalse(results.isEmpty());
    }

    // =========================
    // SECTION TESTS
    // =========================

    @Test
    void testAddSection() {
        app.addSection(testQuestion, "Intro", "This is content", null);
        assertFalse(testQuestion.getSections().isEmpty());
    }

    // =========================
    // SOLUTION TESTS
    // =========================

    @Test
    void testAddSolution() {
        app.addSolution(testQuestion, "testUser",
                "Solution content",
                Language.JAVA,
                Difficulty.EASY,
                new ArrayList<>());

        assertFalse(testQuestion.getSolutions().isEmpty());
    }

    @Test
    void testRemoveSolution() {
        app.addSolution(testQuestion, "testUser",
                "Solution content",
                Language.JAVA,
                Difficulty.EASY,
                new ArrayList<>());

        Solution sol = testQuestion.getSolutions().get(0);
        app.removeSolution(testQuestion, sol);

        assertTrue(testQuestion.getSolutions().isEmpty());
    }

    // =========================
    // COMMENT TESTS
    // =========================

    @Test
    void testAddComment() {
        app.addComment(testQuestion, "testUser", "Nice question!", 5.0);
        assertFalse(testQuestion.getComments().isEmpty());
    }

}