package com.epam.rd.autotasks;

public class CompleteByRequestTask implements Task {

    boolean isFinished;
    boolean completed;

    @Override
    public void execute() {
        if(completed){
            isFinished = true;
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }

    public void complete() {
        completed = true;
    }
}
