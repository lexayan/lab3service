package com.example.laba3service;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);
        Button btnNext = findViewById(R.id.btnNext);

        btnStart.setOnClickListener(v -> {
            Log.d(TAG, "Start service");
            startService(new Intent(this, MusicService.class));
            tvStatus.setText("MusicService запущен");
        });

        btnStop.setOnClickListener(v -> {
            Log.d(TAG, "Stop service");
            stopService(new Intent(this, MusicService.class));
            tvStatus.setText("MusicService остановлен");
        });

        // Next Page открывает окно с заданием по варианту 3
        btnNext.setOnClickListener(v ->
                startActivity(new Intent(this, VariantActivity.class)));
    }
}
