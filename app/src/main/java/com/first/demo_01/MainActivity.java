package com.first.demo_01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Insets handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Button logic
        Button btnAlert = findViewById(R.id.button);

        btnAlert.setOnClickListener(view -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(MainActivity.this);

            builder.setTitle("Mensaje del sistema")
                    .setMessage("ALERTA PRESIDENCIAL.")
                    .setPositiveButton("NO", (dialog, which) -> dialog.dismiss());

            builder.show();
        });

        EditText textoPssword = findViewById(R.id.textoContraseña);


        // boton para la calculadora
        Button btnCalculadora = findViewById(R.id.btnToCalculadora);
        btnCalculadora.setOnClickListener(view -> {
            if (textoPssword.getText().toString().trim().equals("Admin")){
                Intent intent = new Intent(MainActivity.this, CalculadoraActivity.class);
                startActivity(intent);
            }else{
                AlertDialog.Builder builder =
                        new AlertDialog.Builder(MainActivity.this);

                builder.setTitle("Mensaje del sistema")
                        .setMessage("Contraseña Incorrecta.")
                        .setPositiveButton("NO", (dialog, which) -> dialog.dismiss());

                builder.show();
            }

        });


    }
}