package com.example.todolist;

public class task {

    private String title;
    private String dateTime;

    public task(String title, String dateTime){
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
