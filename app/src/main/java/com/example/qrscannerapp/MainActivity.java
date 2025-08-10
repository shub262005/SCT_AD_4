package com.example.qrscannerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button scanBtn, generateBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        scanBtn = findViewById(R.id.scanBtn);
        generateBtn = findViewById(R.id.generateBtn);

        scanBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ScanActivity.class);
            startActivity(intent);
        });

        generateBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GenerateActivity.class);
            startActivity(intent);
        });
    }
}
