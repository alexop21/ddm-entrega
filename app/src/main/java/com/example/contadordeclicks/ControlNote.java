package com.example.contadordeclicks;

import android.content.Context;
import android.database.Cursor;

public class ControlNote {
    private DAOnote dao;

    public ControlNote(Context context) {
        this.dao = new DAOnote(context);
    }

    public void registerNote(Note note) {
        dao.insertNote(note);
    }

    public Cursor list() {
        return dao.getNoteList();
    }
}