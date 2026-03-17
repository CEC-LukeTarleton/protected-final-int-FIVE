package com.model;

import java.util.ArrayList;
import java.util.UUID;

public class UserList {

    private static UserList userList;
    private ArrayList<User> users;

    /**
     * Private constructor to prevent instantiation from outside the class.
     * Initializes the users list.
     */
    private UserList() {
        users = DataLoader.getUsers();
    }

    public static UserList getInstance() {
        if (userList == null) {
            userList = new UserList(); //if instance is null, initialize witin questionlist constructor
        }
        return userList;
    }

    /**
     * Returns the user object with the specified username.
     *
     * @param userName The username of the user to retrieve.
     * @return The User object with the specified username, or null if not
     * found.
     */
    public User getUser(String userName, String userPassword) {
        for (User user : users) {
            if (user.getUsername().equals(userName)) { //if you can find the username, then check if the password matches, if it does return user.
                if (user.getPassword().equals(userPassword)) {
                    return user;
                }

            }
        }
        return null;
    }

    /**
     * Returns the user object with the specified UUID.
     *
     * @param id The UUID of the user to retrieve.
     * @return The User object with the specified UUID, or null if not found.
     */
    public User getUser(UUID id) {
        for (User user : users) {
            if (user.getGenUUID().equals(id)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Returns a list of all users in the UserList.
     *
     * @return A complete list of all users found within UserList.
     */
    public ArrayList<User> getUserList() {
        ArrayList<User> users = new ArrayList<>();
        for (int i = 0; i < this.users.size(); i++) {
            users.add(this.users.get(i));
        }
        return users;
    }

    /**
     * Adds a new user to the list.
     *
     * @param user The user to be added to the list.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Removes a user from the list.
     *
     * @param user The user to be removed from the list.
     */
    public void removeUser(User user) {
        users.remove(user);
    }

}
