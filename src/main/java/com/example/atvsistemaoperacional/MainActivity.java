package com.example.atvsistemaoperacional;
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

public class MainActivity extends AppCompatActivity {
    private EditText etNumeros;
    private TextView tvResultado;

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

        etNumeros = findViewById(R.id.etNumeros);
        etNumeros.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

        tvResultado = findViewById(R.id.tvResultado);

        Button btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(op -> calc());
    }

    private void calc() {
        String entrada = etNumeros.getText().toString().trim();

        if (entrada.isEmpty()) {
            tvResultado.setText("Por favor, digite os números.");
            return;
        }

        // Divide a string pelos espaços em branco
        String[] arrayStrings = entrada.split("\\s+");

        if (arrayStrings.length != 20) {
            tvResultado.setText("Erro: Você digitou " + arrayStrings.length + " números.\nÉ necessário digitar exatamente 20.");
            return;
        }

        int menor = Integer.MAX_VALUE;
        int maior = Integer.MIN_VALUE;

        try {
            for (String s : arrayStrings) {
                int num = Integer.parseInt(s);

                if (num < 0) {
                    tvResultado.setText("Erro: O número " + num + " é negativo.\nDigite apenas valores positivos.");
                    return;
                }

                if (num > maior) maior = num;
                if (num < menor) menor = num;
            }

            String resultadoFinal = "Resultado:\nMaior valor: " + maior + "\nMenor valor: " + menor;
            tvResultado.setText(resultadoFinal);

        } catch (NumberFormatException e) {
            tvResultado.setText("Erro: Um ou mais valores não são números inteiros válidos.");
        }
    }
}