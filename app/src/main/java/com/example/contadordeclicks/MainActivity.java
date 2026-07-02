package com.example.contadordeclicks;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageButton azul;
    ImageButton vermelho;
    Button limpar;
    DesenhoView desenho;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        desenho = findViewById(R.id.desenhoView);
        limpar = findViewById(R.id.button);
        limpar.setOnClickListener(v -> desenho.limpar());
        azul = findViewById(R.id.botaoazul);
        azul.setOnClickListener(v -> desenho.setCor(Color.BLUE));
        vermelho = findViewById(R.id.botaovermelho);
        vermelho.setOnClickListener(v -> desenho.setCor(Color.RED));
    }
}