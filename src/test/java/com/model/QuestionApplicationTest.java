package com.model;

import com.model.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test; 

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * QuestionApplication Test Class by: Oluwanifemi Maiorano
 */
public class QuestionApplicationTest {

    private QuestionApplication app;
    private User testUser;
    private Question testQuestion;

    @BeforeEach
    public void setUp() {
        QuestionList.getInstance().getQuestionList().clear();
        UserList.getInstance().getUserList().clear();

        System.out.println("SYSTEM RESET");

        app = new QuestionApplication();

        //Test User Creation
        app.mkAccount("neif", "password123",
                LocalDate.of(2000, 1, 1),
                "test@email.com",
                Roles.USER);

        testUser = app.loginAccount("neif", "password123");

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

    //ACCOUNT TESTS
    @Test
    public void testLoginSuccess() {
        User user = app.loginAccount("neif", "password123");
        assertNotNull(user);
        assertEquals("neif", user.getUsername());
    }

    @Test
    public void testLoginFailure() {
        User user = app.loginAccount("random", "3u1231289");
        assertNull(user);
    }

    @Test
    public void testLogout() {
        boolean result = app.logout();
        assertTrue(result);
    }

    //QUESTION TESTS
    @Test
    public void testAddQuestion() {
        assertNotNull(testQuestion);
        assertEquals("Test Question", testQuestion.getTitle());
    }

    @Test
    public void testSelectQuestionValid() {
        Question selected = app.selectQuestion(1);
        assertNotNull(selected);
    }

    @Test
    public void testSelectQuestionInvalid() {
        Question selected = app.selectQuestion(999);
        assertNull(selected);
    }

    //FAVORITES TESTS
    @Test
    public void testAddFavoriteQuestion() {
        app.addFavoriteQuestion(testQuestion);
        assertTrue(testUser.getFavoriteQuestions().contains(testQuestion));
    }

    @Test
    public void testRemoveFavoriteQuestion() {
        app.addFavoriteQuestion(testQuestion);
        app.removeFavoriteQuestion(testQuestion);
        assertFalse(testUser.getFavoriteQuestions().contains(testQuestion));
    }

    @Test
    public void testAddFavoriteWithoutLogin() {
        app.logout(); //make sure no user

        app.addFavoriteQuestion(testQuestion);

        //nothing should crash n should be no favorites added
        assertTrue(true); //mainly checking no exception
    }

    @Test
    public void testAddDuplicateFavorite() {
        app.addFavoriteQuestion(testQuestion);
        app.addFavoriteQuestion(testQuestion);

        assertEquals(1, testUser.getFavoriteQuestions().size());
    }

    //SEARCH TESTS
    @Test
    public void testFindQuestionByTitle() {
        ArrayList<Question> results = app.findQuestionByTitle("Test Question");
        assertFalse(results.isEmpty()); //this should return false, because the list should NOT be empty
    }

    @Test
    public void testFindQuestionByTitleExactMatch() {
        ArrayList<Question> results = app.findQuestionByTitle("Test Question");

        assertEquals("Test Question", results.get(0).getTitle());
    }

    @Test
    public void testSelectFromEmptySearch() {
        Question result = app.selectFromLastSearch(1);
        assertNull(result);
    }

    @Test
    public void testFindQuestionByCategory() {
        ArrayList<Question> results = app.findQuestionByCategory(Category.Other);
        assertFalse(results.isEmpty()); //same thing here, should not be false.
    }

    @Test
    public void testFindQuestionByLanguage() {
        ArrayList<Question> results = app.findQuestionByLanguage(Language.JAVA);
        assertFalse(results.isEmpty());
    }

    @Test
    public void testFindQuestionByDifficulty() {
        ArrayList<Question> results = app.findQuestionByDifficulty(Difficulty.EASY);
        assertFalse(results.isEmpty());
    }

    @Test
    public void testFindQuestionByGoalTime() {
        ArrayList<Question> results = app.findQuestionByGoalTime(GoalTime.FIFTEEN_MINUTES);
        assertFalse(results.isEmpty());
    }

    @Test
    public void testFindQuestionByCourse() {
        ArrayList<Question> results = app.findQuestionByCourse(Course.CSCE145);
        assertFalse(results.isEmpty());
    }

    // SECTION TESTS
    @Test
    public void testAddSection() {
        app.addSection(testQuestion, "Intro", "This is content", null);
        assertFalse(testQuestion.getSections().isEmpty());
    }

    // SOLUTION TESTS
    @Test
    public void testAddSolution() {
        app.addSolution(testQuestion, testUser.getUsername(),
                "Solution content",
                Language.JAVA,
                Difficulty.EASY,
                new ArrayList<>());

        assertFalse(testQuestion.getSolutions().isEmpty());
    }

    @Test
    public void testRemoveSolution() {
        app.addSolution(testQuestion, "jblick",
                "Solution content",
                Language.JAVA,
                Difficulty.EASY,
                new ArrayList<>());

        Solution sol = testQuestion.getSolutions().get(0);
        app.removeSolution(testQuestion, sol);

        assertTrue(testQuestion.getSolutions().isEmpty());
    }

    @Test
    public void testRemoveSolutionNotOwner() {
        //create another user
        app.mkAccount("otherUser", "pass",
                LocalDate.of(2000, 1, 1),
                "other@email.com",
                Roles.USER);

        app.addSolution(testQuestion, "testUser",
                "Solution content",
                Language.JAVA,
                Difficulty.EASY,
                new ArrayList<>());

        Solution sol = testQuestion.getSolutions().get(0);

        //login as different user
        app.loginAccount("otherUser", "pass");

        app.removeSolution(testQuestion, sol);

        //should NOT be removed since the user aint the owner
        assertFalse(testQuestion.getSolutions().isEmpty());
    }

    // @Test
    // public void testAddCommentToSolution() {
    //     app.addSolution(testQuestion, "jblick",
    //             "Solution content",
    //             Language.JAVA,
    //             Difficulty.EASY,
    //             new ArrayList<>());
    //     Solution sol = testQuestion.getSolutions().get(0);
    //     app.commentOnSolution(sol, sol.getContent(), testUser); //we can not currently comment on solutions. need to implement this.
    // }
    //COMMENT TESTS
    @Test
    public void testAddComment() {
        app.addComment(testQuestion, "munyun", "Nice question!", 5.0);
        assertFalse(testQuestion.getComments().isEmpty());
    }

    //STREAK TESTS
    @Test
    public void testCompleteDailyTask() {
        int before = app.getStreakCount();

        app.completeDailyTask();

        int after = app.getStreakCount();

        assertEquals(before + 1, after);
    }

}
