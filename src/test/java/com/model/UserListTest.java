package com.model;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

/**
 * UserList Class Test
 * Tested by Deyshawn Glover
 */
public class UserListTest {
    private UserList userlist;
    private User user1;
    private User user2;
    private LocalDate DOB;

    @Before
    public void setUp() {
        userlist = UserList.getInstance();
        DOB = LocalDate.of(2000, 1, 1);
        user1 = new User(UUID.randomUUID(), "testuser1", "password123", "testuser1@gmail.com", DOB, Roles.USER, 0);
        user2 = new User(UUID.randomUUID(), "testuser2", "password456", "testuser2@gmail.com", DOB, Roles.STUDENT, 0);
        userlist.getUserList().add(user1);
        userlist.getUserList().add(user2);
    }

    /**
     * Tests the findDupUser method to ensure it correctly identifies duplicate
     * usernames.
     */
    @Test
    public void testFindDuplicateUser() {
        assertEquals(user1, userlist.findDupUser("testuser1"));
    }

    @Test
    public void testFindDuplicateUserCaseInsensitive() {
        assertEquals(user1, userlist.findDupUser("TESTUSER1"));
    }

    @Test
    public void testFindDuplicateUserNotFound() {
        assertNull(userlist.findDupUser("nope"));
    }

    /**
     * Tests the addUser method to ensure that a new user is added to the list
     * correctly.
     */
    @Test
    public void testAddUser() {
        User newUser = new User(UUID.randomUUID(), "newuser", "newpassword", "new@test.com", DOB, Roles.USER, 0);
        userlist.addUser(newUser);
        assertTrue(userlist.getUserList().contains(newUser));
    }

    @Test
    public void testRemoveUser() {
        userlist.removeUser(user1);
        assertFalse(userlist.getUserList().contains(user1));
    }

    /**
     * Tests the mkAccount method to ensure that a new account is created correctly
     * and that duplicate usernames are handled.
     */
    @Test
    public void testMkAccountCreatesUser() {
        userlist.mkAccount(UUID.randomUUID(), "fresh", "uniquepassword", DOB, "fresh@test.com", "U87654321",
                Roles.USER);
        assertNotNull(UserList.getInstance().findDupUser("fresh"));
    }

    @Test
    public void testMkAccountNonUSC() {
        UUID newId = UUID.randomUUID();
        userlist.mkAccount(newId, "nonusc", "password", DOB, "nonusc@test.com", "U87654321", Roles.USER);

        assertNotNull(UserList.getInstance().findDupUser("nonusc"));
    }
}
