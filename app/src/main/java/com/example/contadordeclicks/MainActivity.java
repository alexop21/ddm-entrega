package com.example.contadordeclicks;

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
    ImageView imgResult;
    Button botao;
    EditText peso,altura;
    TextView classif,result;
    double nPeso,nAltura,IMC;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imgResult = findViewById(R.id.imageView);
        imgResult.setImageResource(R.drawable.perfil);

        botao = findViewById(R.id.button);
        botao.setOnClickListener(v -> {
            peso = findViewById(R.id.etPeso);
            altura = findViewById(R.id.etAltura);
            result = findViewById(R.id.tResult);
            classif = findViewById(R.id.tClass);
            nPeso = Double.parseDouble(peso.getText().toString());
            nAltura = Double.parseDouble(altura.getText().toString());

            IMC = nPeso / (nAltura * nAltura);

            result.setText(String.format("IMC: %.2f", IMC));

            if (IMC < 18.5) {
                classif.setText("Abaixo do peso");
                imgResult.setImageResource(R.drawable.abaixopeso);
                return;
            }
            if (IMC < 25) {
                classif.setText("Peso normal");
                imgResult.setImageResource(R.drawable.normal);
                return;
            }
            if (IMC < 30) {
                classif.setText("Sobrepeso");
                imgResult.setImageResource(R.drawable.sobrepeso);
                return;
            }
            if (IMC < 35) {
                classif.setText("Obesidade grau 1");
                imgResult.setImageResource(R.drawable.obesidade1);
                return;
            }
            if (IMC < 40) {
                classif.setText("Obesidade grau 2");
                imgResult.setImageResource(R.drawable.obesidade2);
                return;
            }
            classif.setText("Obesidade grau 3");
            imgResult.setImageResource(R.drawable.obesidade3);
        });
    }
}