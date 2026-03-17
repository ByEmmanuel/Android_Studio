package com.first.demo_01;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView userInfoTextView;

    private final ActivityResultLauncher<Intent> startForResult = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == AppCompatActivity.RESULT_OK && result.getData() != null) {
                    String userInput = result.getData().getStringExtra("userInput");
                    userInfoTextView.setText(userInput);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userInfoTextView = findViewById(R.id.userInfoTextView);

        Button btnOne = findViewById(R.id.btnOne);
        btnOne.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startForResult.launch(intent);
        });

        Button btnTwo = findViewById(R.id.btnTwo);
        btnTwo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MainActivity3.class)));

        // Button btnThree = findViewById(R.id.btnThree);
        // btnThree.setOnClickListener(v ->
        //        startActivity(new Intent(MainActivity.this, MainActivity.class)));
    }
}