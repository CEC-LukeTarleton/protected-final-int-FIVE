package com.model;

import java.util.ArrayList;
/**
 * Manages the daily tasks and has getter methods to returns a daily task.
 */
public class DailyTask {
    private static DailyTask instance;
    private ArrayList<TaskList> tasks;

    private DailyTask() {
        tasks = DataLoader.getTaskList();
    }

    public static DailyTask getInstance() {
        if (instance == null) {
            instance = new DailyTask(); //if instance is null, initialize witin DailyChallenge constructor
        }
        return instance;
    }

    public ArrayList<TaskList> getTasks() {
        return this.tasks;
    }

    public void displayDailyTask() {
        for (TaskList task : tasks) {
            System.out.println(task);
        }
    }

    public ArrayList<TaskList> getDailyTask() {
        ArrayList<TaskList> tasks = new ArrayList<>();

        for(TaskList tasks : task) {
            if(tasks.isDaily()) {
                tasks.add(tasks);
            }
        }

        return tasks;
    }
}
