package com.example.contadordeclicks;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button prev, next;
    ImageView imageV;
    int image [] = new int []{R.drawable.cachorro,R.drawable.happy,R.drawable.patinho,R.drawable.porquinho};
    int pos=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        next = findViewById(R.id.bNext);
        prev = findViewById(R.id.bPrev);
        imageV = findViewById(R.id.imageView);

        next.setOnClickListener( v -> {
            pos++;
            if (pos>= image.length) {
                pos=0;
            }
            imageV.setImageResource(image[pos]);
        });
        prev.setOnClickListener( v -> {
            pos--;
            if (pos < 0) {
                pos = image.length - 1;
            }
            imageV.setImageResource(image[pos]);
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        imageV.setImageResource(image[0]);
    }
}