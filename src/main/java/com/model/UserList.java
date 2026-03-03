package com.model;

import java.util.ArrayList;

public class UserList{
    
    private static UserList userList;
    private ArrayList<User> users;

    private UserList() {
        users = new ArrayList<>();
    }

    public static UserList getInstance() {
        if (userList == null) {
            userList = new UserList();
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

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {



    }

}