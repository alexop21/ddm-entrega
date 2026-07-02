package com.example.contadordeclicks;

public class Note {
    private int id;
    private String title;
    private String txt;

    public Note(int id, String title, String txt) {
        this.id = id;
        this.title = title;
        this.txt = txt;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTxt() { return txt; }
}
