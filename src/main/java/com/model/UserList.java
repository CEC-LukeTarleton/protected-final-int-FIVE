package com.model;

import java.util.ArrayList;

public class UserList{
    private static UserList userList;
    private ArrayList<User> users;

    /**
     * Private constructor to prevent instantiation from outside the class. Initializes the users list.
     */
    private UserList() {
        users = new ArrayList<>();
    }

    public static UserList getInstance() {
        if (userList == null) {
            DataLoader.loadUsers();
        }
        return userList;
    }

    /**
     * Returns the user object with the specified username.
     * @param userName The username of the user to retrieve.
     * @return The User object with the specified username, or null if not found.
     */
    public User getUser(String userName) {
        for (User user : users) {
            if (user.getUsername().equals(userName)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Adds a new user to the list.
     * @param user The user to be added to the list.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Removes a user from the list.
     * @param user The user to be removed from the list.
     */
    public void removeUser(User user) {
        users.remove(user);
    }

}