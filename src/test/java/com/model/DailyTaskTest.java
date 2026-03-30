package com.model;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

/**
 * Test Class for the Daily Task system.
 * This class verifies the User model's streak logic
 * @author Marshall Pitts
 */

public class DailyTaskTest {
    private QuestionApplication app;
    private User testUser;

    /**
     * Sets up the test environment by initializing the application facade
     * and creating a consistent test user session.
     */
    @Before
    public void setUp() {
        app = new QuestionApplication();
        // Create and login a specific user for streak testing
        app.mkAccount("JimmyBauer", "jimmybuckets", LocalDate.of(1995, 5, 20), "jimmy@test.com", Roles.USER);
        testUser = app.loginAccount("JimmyBauer", "jimmybuckets");
    }

    /**
     * Tests the normal case for completing a daily task.
     * Verifies that calling completeDailyTask successfully increments the 
     * user's streak by exactly one.
     */
    @Test
    public void testCompleteDailyTaskIncrementsStreak() {
        int initialStreak = testUser.getStreak();
        app.completeDailyTask();
        assertEquals("The streak should increment by 1 after completing a task", 
                     initialStreak + 1, testUser.getStreak());
    }

    /**
     * Tests the error case where a task is "completed" without an active login.
     * Verifies that the system handles a null currentUser
     */
    @Test
    public void testCompleteDailyTaskWithNoUser() {
        app.logout();
        app.completeDailyTask();
        assertTrue("System should handle null user sessions gracefully", true);
    }

    /**
     * Tests the available daily tasks from the DataLoader.
     * Ensures the system returns the correct hardcoded tasks assigned to users.
     */
    @Test
    public void testGetTaskListContents() {
        ArrayList<TaskList> tasks = DataLoader.getTaskList();
        assertNotNull("Task list should not be null", tasks);
        assertEquals("Should have exactly 2 hardcoded tasks", 2, tasks.size());
        assertEquals("First task should be 'Add a comment'", "Add a comment", tasks.get(0).getTaskDescription());
    }

    /**
     * Tests the system when finishing a task with no users in session
     */
    @Test
    public void testCompleteTaskWhileLoggedOut() {
        app.logout();
        app.completeDailyTask();
        assertTrue("Logged out completion should not crash", true);
    }
}