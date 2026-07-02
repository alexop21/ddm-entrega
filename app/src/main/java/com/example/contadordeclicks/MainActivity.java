package com.example.contadordeclicks;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView imgMain;
    Button botao;
    EditText peso,altura;
    String strPeso,strAltura;
    Intent intent;
    Bundle bundle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imgMain = findViewById(R.id.imageView);
        imgMain.setImageResource(R.drawable.perfil);
        botao = findViewById(R.id.button);

        botao.setOnClickListener(v -> {
            peso = findViewById(R.id.etPeso);
            altura = findViewById(R.id.etAltura);
            strPeso = peso.getText().toString();
            strAltura = altura.getText().toString();

            intent = new Intent(MainActivity.this, ResultActivity.class);

            bundle = new Bundle();

            bundle.putString("CHAVE_PESO", strPeso);
            bundle.putString("CHAVE_ALTURA", strAltura);

            intent.putExtras(bundle);
            startActivity(intent);
        });
    }
}