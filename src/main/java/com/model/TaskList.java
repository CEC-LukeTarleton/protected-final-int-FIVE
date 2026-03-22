package com.model;

/**
 * This class defines a specific task avaiable in the system
 */

public class TaskList {
    private String taskDescription;
    private boolean isDaily;

    /**
     * Creates a new TaskList item with the objective and status of the task
     * @param taskDescription The text describing the objective required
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
    @Override
    public String toString() {
        return taskDescription;
    }
    
}
