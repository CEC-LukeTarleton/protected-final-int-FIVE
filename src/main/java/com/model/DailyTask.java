package com.model;

import java.util.ArrayList;
/**
 * Manages the daily tasks and has getter methods to returns a daily task.
 */
public class DailyTask {
    private static DailyTask instance;
    private ArrayList<TaskList> tasks;
    /**
     * DailyTask constructor initalizing DailyTask List
     */
    private DailyTask() {
        tasks = DataLoader.getTaskList(); // is this supposed to be a file being loaded? i dont see anything
    }
    /**
     * returns instance of Daily Task. If no instance exstis then one is created.
     * @return Returns type instance of DailyTask
     */
    public static DailyTask getInstance() {
        if (instance == null) {
            instance = new DailyTask(); //if instance is null, initialize witin DailyChallenge constructor
        }
        return instance;
    }
    /**
     * Gets all Task in TaskList
     * @return type Arraylist of TaskList
     */
    public ArrayList<TaskList> getTasks() {
        return this.tasks;
    }
    /**
     * Displays all the daily task in the tasks list
     */
    public void displayDailyTask() {
        for (TaskList task : tasks) {
            System.out.println(task);
        }
    }
    /**
     * Gets the daily tasks
     * @return the daily task based on a list of tasks
     */
    public ArrayList<TaskList> getDailyTask() {
        ArrayList<TaskList> daily = new ArrayList<>();

        for(TaskList task : this.tasks) {
            if(task.isDaily()) {
                daily.add(task);
            }
        }

        return daily;
    }
}
