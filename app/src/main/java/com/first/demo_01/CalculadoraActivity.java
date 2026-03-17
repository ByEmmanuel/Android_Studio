package com.first.demo_01;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculadoraActivity extends AppCompatActivity {

    private EditText editTextA;
    private EditText editTextB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.calculadora_layout);

        // Insets handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Button logic
        Button btnCalcular = findViewById(R.id.calcularBtn);
        editTextA = findViewById(R.id.valorA);
        editTextB = findViewById(R.id.valorB);

        btnCalcular.setOnClickListener( view -> {
            try {
                // logica para obtener el texto de la vista
                String valorAString = editTextA.getText().toString().trim();
                String valorBString = editTextB.getText().toString().trim();

                if (valorAString.isEmpty() || valorBString.isEmpty()) {
                    Toast.makeText(this, "Por favor, ingresa ambos valores", Toast.LENGTH_SHORT).show();
                    return;
                }

                // parsear numeros
                int valA = Integer.parseInt(valorAString);
                int valB = Integer.parseInt(valorBString);
                int resultado = valA + valB;

                // El error era que .setMessage() recibía un int directamente, 
                // y Android intentaba buscarlo como un ID de recurso (String resource).
                // Al concatenarlo con texto o usar String.valueOf(), se soluciona el crash.
                new AlertDialog.Builder(this)
                        .setTitle("Resultado")
                        .setMessage("La suma es: " + resultado)
                        .setPositiveButton("Ok", (dialog, which) -> dialog.dismiss())
                        .setCancelable(true)
                        .show();

            } catch (NumberFormatException ex) {
                Toast.makeText(this, "Ingresa solo números enteros válidos", Toast.LENGTH_LONG).show();
            }
        });
    }
}
