package com.model;

import java.util.ArrayList;

public class DailyTask {
    private static DailyTask instance;
    private ArrayList<TaskList> tasks;

    private DailyTask() {
        tasks = DataLoader.getTaskList();
    }

    
}
