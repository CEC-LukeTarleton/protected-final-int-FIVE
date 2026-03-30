package com.model;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * Unit tests for the TaskList class to verify task descriptions 
 * and daily requirement flags.
 * @author Marshall Pitts
 */
public class DailyTaskTest {

    /**
     * Tests that a daily task is correctly initialized with its description.
     */
    @Test
    public void testTaskListConstructorDaily() {
        TaskList task = new TaskList("Add a comment", true);
        assertEquals("Add a comment", task.getTaskDescription());
        assertTrue(task.isDaily());
    }

    /**
     * Tests that a non-daily task correctly returns false for the isDaily check.
     */
    @Test
    public void testNonDailyTask() {
        TaskList task = new TaskList("One-time Setup", false);
        assertFalse(task.isDaily());
    }

    /**
     * Verifies that the toString method returns the exact task description 
     * for UI display purposes.
     */
    @Test
    public void testToStringImplementation() {
        String desc = "Search for a question";
        TaskList task = new TaskList(desc, true);
        assertEquals(desc, task.toString());
    }
}
