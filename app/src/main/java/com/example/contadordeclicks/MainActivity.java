package com.example.contadordeclicks;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private ControlNote controller;
    private ListView listView;
    Cursor cursor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        controller = new ControlNote(this);
        listView = findViewById(R.id.listView);
        cursor = controller.list();
        if (cursor.getCount() == 0) {
            controller.registerNote(new Note(0, "Primeira Nota", "Texto de teste"));
        }

        showNotes();
    }

    private void showNotes() {
        cursor = controller.list();
        String[] de = {"title"};
        int[] para = {android.R.id.text1};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this, android.R.layout.simple_list_item_1, cursor, de, para, 0);
        listView.setAdapter(adapter);
    }
}