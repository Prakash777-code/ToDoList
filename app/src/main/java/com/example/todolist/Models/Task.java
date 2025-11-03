package com.example.todolist.Models;

public class Task {

    private String title;
    private String dateTime;

    public Task(String title, String dateTime){
        this.title = title;
        this.dateTime = dateTime;
    }

    public String getTitle(){
        return title;
    }

    public String getDateTime(){
        return dateTime;
    }
}
