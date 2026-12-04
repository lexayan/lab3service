package com.example.laba3service;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Второе окно: вариант 3 через сервис.
 * MessageService каждые 10 секунд выводит Toast и пишет в LogCat.
 */
public class VariantActivity extends AppCompatActivity {

    private static final String TAG = "VariantActivity";
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_variant);

        tvStatus = findViewById(R.id.tvStatus);
        Button btnStart = findViewById(R.id.btnStartMsg);
        Button btnStop = findViewById(R.id.btnStopMsg);
        Button btnQuit = findViewById(R.id.btnQuit);

        btnStart.setOnClickListener(v -> {
            Log.d(TAG, "Запустить сервис");
            startService(new Intent(this, MessageService.class));
            tvStatus.setText("Сервис запущен, сообщения каждые 10 сек (Toast + LogCat)");
        });

        btnStop.setOnClickListener(v -> {
            Log.d(TAG, "Остановить сервис");
            stopService(new Intent(this, MessageService.class));
            tvStatus.setText("Сервис остановлен");
        });

        btnQuit.setOnClickListener(v -> finish());
    }
}
