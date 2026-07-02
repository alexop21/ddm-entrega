package com.example.contadordeclicks;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    double nPeso, nAltura, IMC;
    TextView result, classif,tPeso,tAltura;
    ImageView imgResult;
    Intent intent;
    Bundle bundleResult;
    String strPeso,strAltura;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        result = findViewById(R.id.result);
        classif = findViewById(R.id.classif);
        imgResult = findViewById(R.id.imgResult);
        tPeso = findViewById(R.id.tPeso);
        tAltura = findViewById(R.id.tAltura);
        imgResult.setImageResource(R.drawable.perfil);


        intent = getIntent();

        if (intent != null) {
            bundleResult = intent.getExtras();

            if (bundleResult != null) {
                strPeso = bundleResult.getString("CHAVE_PESO");
                strAltura = bundleResult.getString("CHAVE_ALTURA");

                tPeso.setText("Peso: " + strPeso + " kg");
                tAltura.setText("Altura: " + strAltura + " m");

                nPeso = Double.parseDouble(strPeso);
                nAltura = Double.parseDouble(strAltura);

                IMC = nPeso / (nAltura * nAltura);
                result.setText(String.format("%.2f", IMC));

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


            }
        }
    }
}