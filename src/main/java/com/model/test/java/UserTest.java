package com.model.test.java;

import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.Before;

/**
 * User tested by Deyshawn
 */

import org.junit.Test;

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

    @Test
    public void testUser() {
        assertTrue(true);
    }

    @Test
    public void testLoginAccount() {
        User user = new User(null, "testuser", "password123", null, null, null, 0);
        assertTrue(user.loginAccount("testuser", "password123"));
    }
}