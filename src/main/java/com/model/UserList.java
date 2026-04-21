package com.model;

import java.time.LocalDate;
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
     * Clears the list of users. This method will remove all user data from the
     */
    public void clearUserList() {
        UserList.getInstance().getUserList().clear();
    }

    /**
     * Returns the user object with the specified username.
     *
     * @param userName The username of the user to retrieve.
     * @return The User object with the specified username, or null if not
     * found.
     */
    public User getUser(String userName, String userPassword) {
        //since the first thing we check for will always be a string, and username, email, and USCID
        //are all strings, check for all 3 of these in here.
        for (User user : users) {
            if (user.getUsername().equals(userName)) { //if you can find the username, then check if the password matches, if it does return user.
                if (user.getPassword().equals(userPassword)) {
                    return user;
                }

            }
            //if you can't find the username, maybe they tried to log in with email instead::: 

            if (user.getEmail().equals(userName)) {
                if (user.getPassword().equals(userPassword)) {
                    return user;
                }

            }

            //if you can't find email. try USCID:::
            if (user.getUSCID() != null && user.getUSCID().equals(userName)) { //well, check if they have a USCID first.
                if (user.getPassword().equals(userPassword)) {
                    return user;
                }
            }

        }
        return null; //if you can't find the username, email, or USCID, return null.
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

    public User findDupUser(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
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

    /**
     * Creates a new account for the user with the provided information.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @param DOB the date of birth of the user
     * @param email the email of the user
     * @param USCID the USC ID of the user
     */
    public void mkAccount(UUID id, String username, String password, LocalDate DOB, String email, String USCID, Roles role) {

        if (UserList.getInstance().findDupUser(username) != null)
        {
            System.out.println("An account with that username already exists. Please choose a different username.");
            return;
        }

        User newUser = new User(id, username, password, email, USCID, DOB, role, 0, 0, 0); //a UUID will be generated in newUser, as for now its null.
        userList.addUser(newUser);
        DataWriter.saveUsers();
    }

    /**
     * Overloaded mkAccount method for users who are not USC students.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @param DOB the date of birth of the user
     * @param email the email of the user
     */
    public void mkAccount(UUID id, String username, String password, LocalDate DOB, String email, Roles role) {
        if (UserList.getInstance().findDupUser(username) != null)
        {
            System.out.println("An account with that username already exists. Please choose a different username.");
            return;
            
        } 
        User newUser = new User(id, username, password, email, DOB, role, 0, 0,0);
        userList.addUser(newUser);
        DataWriter.saveUsers();
    }
    

}
