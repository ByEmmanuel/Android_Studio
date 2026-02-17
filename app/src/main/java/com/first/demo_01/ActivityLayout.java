package com.first.demo_01;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityLayout extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(ActivityLayout.this, MainActivity.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}