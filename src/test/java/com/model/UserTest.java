package com.model;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

import org.junit.Before;

/**
 * User Class Test
 * Tested by Deyshawn Glover
 */

import org.junit.Test;

import com.model.Category;
import com.model.Course;
import com.model.Difficulty;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.model.Roles;
import com.model.User;
import com.model.UserList;

public class UserTest {

    private User user;
    private UUID id;
    private LocalDate DOB;

    @Before
    public void setUp() {
        id = UUID.randomUUID();
        DOB = LocalDate.of(2000, 1, 1);
        user = new User(id, "testuser", "password123", "test@example.com", DOB, null, 0);
    }

    // Test that the User constructor correctly assigns values
    @Test
    public void testUserConstructorWithID() {
        assertEquals(id, user.getGenUUID());
        assertEquals("testuser", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("U12345678", user.getUSCID());
        assertEquals(DOB, user.getDOB());
        assertEquals(Roles.USER, user.getRole());
        assertEquals(0, user.getStreak());
    }

    @Test
    public void testConstructorGeneratesIdWhenNull() {
        User newUser = new User(null, "user", "password", "email", "U000", DOB, Roles.USER, 0);
        assertNotNull(newUser.getGenUUID());
    }

    /**
     * Tests the isMatch method, ensuring that it correctly identifies matching
     * credentials and rejects incorrect ones.
     */
    @Test
    public void testIsMatchUsername() {
        assertTrue(user.isMatch("testuser", "password123"));
    }

    @Test
    public void testIsMatchWrongPassword() {
        assertFalse(user.isMatch("testuser", "wrongpassword"));
    }

    @Test
    public void testIsMatchEmail() {
        assertTrue(user.isMatch("test@example.com", "password123"));
    }

    @Test
    public void testIsMatchUUID() {
        assertTrue(user.isMatch(id, "password123"));
    }

    /**
     * Tests the Favorite Question Methods, ensuring that questions can be added and
     * removed from the user's favorites list correctly.
     */

    @Test
    public void testAddFavoriteQuestion() {
        Question question = new Question("testuser", "Test Question", "This is a test question", Category.Inheritance,
                Language.JAVA, GoalTime.FIFTEEN_MINUTES, Difficulty.EASY, "Test Source", true, Course.CSCE146,
                UUID.randomUUID(), new ArrayList<>());
        user.addFavoriteQuestion(question);
        assertTrue(user.getFavoriteQuestions().contains(question));
    }

    @Test
    public void testRemoveFavoriteQuestion() {
        Question question = new Question("testuser", "Test Question", "This is a test question", Category.Inheritance,
                Language.JAVA, GoalTime.FIFTEEN_MINUTES, Difficulty.EASY, "Test Source", true, Course.CSCE146,
                UUID.randomUUID(), new ArrayList<>());
        user.addFavoriteQuestion(question);
        user.removeFavoriteQuestion(question);
        assertFalse(user.getFavoriteQuestions().contains(question));
    }

    @Test
    public void testGetPreviousQuestions() {
        Question question1 = new Question("testuser", "Test Question 1", "This is a test question 1",
                Category.Inheritance, Language.JAVA, GoalTime.FIFTEEN_MINUTES, Difficulty.EASY, "Test Source", true,
                Course.CSCE146, UUID.randomUUID(), new ArrayList<>());
        Question question2 = new Question("testuser", "Test Question 2", "This is a test question 2",
                Category.Inheritance, Language.JAVA, GoalTime.FIFTEEN_MINUTES, Difficulty.EASY, "Test Source", true,
                Course.CSCE146, UUID.randomUUID(), new ArrayList<>());
        user.getPreviousQuestion(question1);
        user.getPreviousQuestion(question2);
        assertTrue(user.getFavoriteQuestions().contains(question1));
        assertTrue(user.getFavoriteQuestions().contains(question2));
    }

    /**
     * Tests for Roles and Approve User Methods, ensuring that user roles can be
     * correctly assigned and that the approveUser method functions as intended.
     */
    @Test
    public void testisAdmin() {
        User adminUser = new User(UUID.randomUUID(), "admin", "adminpass", "a@a.com", DOB, Roles.ADMIN, 0);
        assertTrue(adminUser.isAdmin());
        assertFalse(user.isAdmin());
    }

    @Test
    public void isEditor() {
        User editorUser = new User(UUID.randomUUID(), "editor", "editorpass", "e@e.com", DOB, Roles.EDITOR, 0);
        assertTrue(editorUser.isEditor());
        assertFalse(user.isEditor());
    }

    /**
     * Approve User Tests
     * This test verifies that the approveUser method correctly changes a user's
     * role from USER to EDITOR.
     */
    @Test
    public void testApproveUser_StudentBecomesUser() {
        User approver = new User(id, "approver", "password123", "a@a.com", DOB, Roles.ADMIN, 0);
        User student = new User(UUID.randomUUID(), "student", "password123", "s@s.com", DOB, Roles.USER, 0);

        approver.approveUser(student);
        assertEquals(Roles.USER, student.getRole());
    }

    @Test
    public void testApproveUser_AdminCannotApprove() {
        User admin = new User(id, "admin", "password123", "a@a.com", DOB, Roles.ADMIN, 0);
        User student = new User(UUID.randomUUID(), "student", "password123", "s@s.com", DOB, Roles.USER, 0);

        admin.approveUser(student);
        assertEquals(Roles.USER, student.getRole());
    }

    /**
     * Streak tests, ensuring that the user's streak can be correctly incremented
     * and reset.
     */
    @Test
    public void testIncrementStreak() {
        assertEquals(0, user.getStreak());
        user.incrementStreak();
        assertEquals(1, user.getStreak());
    }

    /**
     * Login Account Tests, ensuring that the loginAccount method correctly
     * validates user credentials and returns the appropriate user object.
     */

    @Test
    public void testLoginAccount() {
        User loginUser = new User(UUID.randomUUID(), "testuser", "password123", "testuser@test.com", DOB, Roles.USER,
                0);
        UserList userList = UserList.getInstance();
        userList.addUser(loginUser);
        User result = loginUser.loginAccount("testuser", "password123");
        assertEquals(loginUser, result);
    }

    @Test
    public void testLoginAccountByEmail() {
        User loginUser = new User(UUID.randomUUID(), "testuser", "password123", "testuser@test.com", DOB, Roles.USER,
                0);
        UserList userList = UserList.getInstance();
        userList.addUser(loginUser);
        User result = loginUser.loginAccountByEmail("testuser@test.com", "password123");
        assertEquals(loginUser, result);
    }

    @Test
    public void testLoginAccountByUSCID() {
        User loginUser = new User(UUID.randomUUID(), "testuser", "password123", "testuser@test.com", DOB, Roles.USER,
                0);
        UserList userList = UserList.getInstance();
        userList.addUser(loginUser);
        User result = loginUser.loginAccountByUSCID("testuser", null);
        assertEquals(loginUser, result);
    }

}