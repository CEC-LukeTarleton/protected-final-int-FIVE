package com.model.test.java;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.Before;

/**
 * User Class Test
 * Tested by Deyshawn Glover
 */

import org.junit.Test;

import com.model.Roles;
import com.model.User;

public class UserTest {
    
    private User user;
    private UUID id;
    private LocalDate DOB;

    @Before
    public void setUp() {
        id = UUID.randomUUID();
        DOB = LocalDate.of(2000, 1, 1);
        user = new User(id, "testuser", "password123", "USCID123@gmail.com", DOB, null, 0);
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
}