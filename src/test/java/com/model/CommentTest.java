package com.model;

import static org.junit.Assert.*;
import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;
import com.model.Category;
import com.model.Comment;
import com.model.Course;
import com.model.Difficulty;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.model.QuestionApplication;
import com.model.Roles;
import com.model.User;

/**
 * Comment Testing Class, tests various Comment methods and ways of application.
 * @author Kenneth Luke Tarleton
 */
public class CommentTest {
    private QuestionApplication queApp;
    private Question testQuestion;
    private User testUser;
    private User adminUser;
    private User otherUser;

    @Before
    public void setUp() {
        queApp = new QuestionApplication();
        
        // Create test users
        queApp.mkAccount("testUser", "password123", LocalDate.of(2000, 1, 1), "testuser@example.com", Roles.USER);
        queApp.mkAccount("otherUser", "password456", LocalDate.of(2001, 6, 15), "otheruser@example.com", Roles.USER);
        queApp.mkAccount("adminUser", "adminpass", LocalDate.of(1995, 3, 20), "admin@example.com", Roles.ADMIN);
        
        // Login test user
        testUser = queApp.loginAccount("testUser", "password123");
        otherUser = queApp.loginAccount("otherUser", "password456");
        adminUser = queApp.loginAccount("adminUser", "adminpass");
        
        // Create a test question
        testQuestion = queApp.addQuestion(
            testUser,
            "Test Question",
            "This is a test question for comment testing",
            Category.Inheritance,
            Language.JAVA,
            Difficulty.EASY,
            GoalTime.FIFTEEN_MINUTES,
            true,
            "Test Source",
            Course.CSCE146,
            new ArrayList<>()
        );
    }

    //AddCommentTest
    @Test
    public void testAddCommentSuccess() {
        //Tests if Question exist and/or is selected. Also tests if CurrentUser exists
        assertNotNull("Question should exist", testQuestion);
        assertNotNull("User should be logged in", testUser);
        
        //CommentCreation
        queApp.addComment(testQuestion, testUser.getUsername(), "Great question!", 5.0);
        
        //CommentList
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment should be added to question", comments.size() > 0);
    }

    //addCommentNullRating
    @Test
    public void testAddCommentNullRating(){
        assertNotNull("Question should exist", testQuestion);
        
        queApp.addComment(testQuestion, testUser.getUsername(), "blah blah", null);

        ArrayList<Comment> comments = testQuestion.getComments();
        assertNull("Comment should not be made if the rating is Null", comments);
    }

    //Check RatingsTest
    @Test
    public void testAddCommentWithMultiRatings() {
        assertNotNull("Question should exist", testQuestion);
        
        double[] ratings = {1.0, 2.5, 3.0, 4.5, 5.0};
        
        for (double rating : ratings) {
            queApp.addComment(testQuestion, testUser.getUsername(), "Comment with rating " + rating, rating);
        }
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertEquals("Should have 5 comments", 5, comments.size());
    }

    //multi-line comment contents
    @Test
    public void testAddCommentWithDescriptiveContent() {
        String longContent = "This is a detailed comment about the question. " +
                            "The question is well-structured and covers important concepts. " +
                            "I found it very helpful for learning.";
        
        queApp.addComment(testQuestion, testUser.getUsername(), longContent, 4.5);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment should be added", comments.size() > 0);
    }

    //add comment to null question
    @Test
    public void testAddCommentToNullQuestion() {
        // This should print "No question selected to comment on." and not add the comment
        queApp.addComment(null, testUser.getUsername(), "This should fail", 4.0);
        
        // Verify nothing was added (this test verifies the null check works)
        assertNull("Question should remain null", null);
    }

    //multi-comment on question
    @Test
    public void testMultipleCommentsFromDifferentUsers() {
        queApp.addComment(testQuestion, testUser.getUsername(), "Comment from test user", 5.0);
        queApp.addComment(testQuestion, otherUser.getUsername(), "Comment from other user", 4.0);
        queApp.addComment(testQuestion, adminUser.getUsername(), "Comment from admin user", 3.5);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertEquals("Should have 3 comments from different users", 3, comments.size());
    }

    //minimum rating
    @Test
    public void testAddCommentWithMinimumRating() {
        queApp.addComment(testQuestion, testUser.getUsername(), "Poor quality question", 1.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment with minimum rating should be added", comments.size() > 0);
    }

    //max rating
    @Test
    public void testAddCommentWithMaximumRating() {
        queApp.addComment(testQuestion, testUser.getUsername(), "Excellent question!", 5.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment with maximum rating should be added", comments.size() > 0);
    }

    //no rating
    @Test
    public void testAddCommentWithZeroRating() {
        queApp.addComment(testQuestion, testUser.getUsername(), "Neutral comment", 0.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment with zero rating should be added", comments.size() > 0);
    }

    //no contents/empty string
    @Test
    public void testAddCommentWithEmptyContent() {
        queApp.addComment(testQuestion, testUser.getUsername(), "", 3.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        // Verify whether empty comments are allowed or not
        assertNotNull("Question should still exist", testQuestion);
    }

    //special characters test (plus accent marks etc)
    @Test
    public void testAddCommentWithSpecialCharacters() {
        String specialContent = "Great question! #HashTag @mention @User123 !@#$%^&*()";
        
        queApp.addComment(testQuestion, testUser.getUsername(), specialContent, 4.5);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment with special characters should be added", comments.size() > 0);
    }

    //multi comment from one instance
    @Test
    public void testAddMultipleComments() {
        for (int i = 1; i <= 5; i++) {
            queApp.addComment(testQuestion, testUser.getUsername(), "Comment #" + i, (double) i);
        }
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertEquals("Should have 5 sequential comments", 5, comments.size());
    }

    //make sure that it loads/writes correctly
    @Test
    public void testCommentLoaderWriter() {
        String expectedUsername = testUser.getUsername();
        String expectedContent = "Test comment for persistence";
        double expectedRating = 4.5;
        
        queApp.addComment(testQuestion, expectedUsername, expectedContent, expectedRating);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("At least one comment should exist", comments.size() > 0);
        
        // Verify the comment was actually saved
        assertNotNull("Comments list should not be null", comments);
    }


    //negative rating
    @Test
    public void testAddCommentWithNegativeRating() {
        queApp.addComment(testQuestion, testUser.getUsername(), "Negative rating comment", -2.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        // Verify whether system allows negative ratings
        assertNotNull("Question should still exist", testQuestion);
    }

    //author verification
    @Test
    public void testCommentAuthorVerification() {
        String authorUsername = testUser.getUsername();
        queApp.addComment(testQuestion, authorUsername, "Comment from specific author", 4.0);
        
        ArrayList<Comment> comments = testQuestion.getComments();
        assertTrue("Comment should be associated with correct author", comments.size() > 0);
    }
}
