package com.example.contadordeclicks;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;


public class MainActivity extends AppCompatActivity {
    EditText min,max;
    TextView resultado;
    Button sort;
    int nMax,nMin,nResultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sort = findViewById(R.id.bSort);
        resultado = findViewById(R.id.tResultado);
        min = findViewById(R.id.etMin);
        max = findViewById(R.id.etMax);

        sort.setOnClickListener(v -> {
            nMin = Integer.parseInt(min.getText().toString());
            nMax = Integer.parseInt(max.getText().toString());
            nResultado = new Random().nextInt((nMax - nMin)+1)+nMin;

            resultado.setText("Resultado: " + nResultado);
        });

    }
}