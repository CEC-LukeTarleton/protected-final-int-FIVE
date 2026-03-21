package com.model;

public class TaskList {
    private String taskDescription;
    private boolean isDaily;

    /**
     * Creates a new TaskList item with the status of the task and description
     * @param taskDescription The text describing the test
     * @param isDaily A boolean for whether the task is a daily task
     */
    public TaskList(String taskDescription, boolean isDaily) {
        this.taskDescription = taskDescription;
        this.isDaily = isDaily;
    }

    /**
     * Checks if the task is marked as daily requirment
     * @return true if the task is daily, false otherwise.
     */
    public boolean isDaily() {
        return isDaily;
    }

    /**
     * Retrives the description of the task
     * @return The string representing the task description
     */
    public String getTaskDescription() {
        return taskDescription;
    }

    /**
     * Returns a string reprensation of the task
     * @return The task description
     */
    public String toString() {
        return taskDescription;
    }
    
}
