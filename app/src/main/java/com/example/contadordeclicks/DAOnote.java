package com.example.contadordeclicks;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.ContactsContract;

public class DAOnote {
    private SQLiteDatabase db;

    public DAOnote(Context context) {
        db = context.openOrCreateDatabase("dbNotes", Context.MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS notes (_id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, txt TEXT)");
    }

    public void insertNote(Note note) {
        ContentValues cv = new ContentValues();
        cv.put("title", note.getTitle());
        cv.put("txt", note.getTxt());
        db.insert("notes", null, cv);
    }

    public Cursor getNoteList() {
        return db.rawQuery("SELECT _id AS _id, title FROM notes", null);
    }

}