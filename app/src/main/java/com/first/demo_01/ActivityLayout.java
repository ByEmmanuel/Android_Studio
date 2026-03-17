package com.first.demo_01;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityLayout extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout);

        // Espera 3 segundos y luego va a MainActivity
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(ActivityLayout.this, MainActivity.class);
            startActivity(intent);
            finish(); // Cierra el splash para que no regrese con "atrás"
        }, 3000);
    }
}