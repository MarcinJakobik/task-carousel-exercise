package com.epam.rd.autotasks;


public class TaskCarousel {

    Task[] tasks;
    int currentTask=0;
    int taskElement=0;

    public TaskCarousel(int capacity) {
        tasks = new Task[capacity];
    }

    public boolean addTask(Task task) {
        boolean added = false;

        if (task != null && !task.isFinished() && !isFull()) {
            for (int i = 0; i < tasks.length; i++) {
                if (tasks[i] == null) {
                    tasks[i] = task;
                    taskElement++;
                    added = true;
                    break;
                }
            }
        }

        return added;
    }

    public boolean execute() {


        if(tasks[currentTask] == null || tasks[currentTask].isFinished()){
            return false;
        }

        tasks[currentTask].execute();
        if(tasks[currentTask].isFinished()){
            removeAt(currentTask);
        }else {
            currentTask++;
        }

        if(currentTask>=taskElement){
            currentTask=0;
        }

        return true;

    }


    public boolean isFull() {
        for (Task t : tasks) {
            if (t == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isEmpty() {
        for (Task t : tasks) {
            if (t != null && !t.isFinished()) {
                return false;
            }
        }
        return true;
    }

    public void removeAt(int index){

            for (int i =index;i<tasks.length-1;i++){
                tasks[i] = tasks[i + 1];
            }
            tasks[tasks.length - 1] = null;
            taskElement--;

        if (currentTask == tasks.length) {
            currentTask = 0;
        }
    }
}

