package com.example.laba3service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

/**
 * Вариант 3: сервис каждые 10 секунд отправляет сообщение
 * (Toast на экран и запись в LogCat), пока его не остановят кнопкой.
 */
public class MessageService extends Service {

    private static final String TAG = "MessageService";
    private static final long INTERVAL_MS = 10_000; // 10 секунд

    private final Handler handler = new Handler(Looper.getMainLooper());
    private int counter = 0;
    private boolean running = false;

    private final Runnable sendTask = new Runnable() {
        @Override
        public void run() {
            counter++;
            String text = "Сообщение №" + counter + " отправлено (10 сек)";
            Log.d(TAG, text);
            Toast.makeText(getApplicationContext(), text, Toast.LENGTH_SHORT).show();
            handler.postDelayed(this, INTERVAL_MS); // планируем следующее сообщение
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand");
        if (!running) {
            running = true;
            Toast.makeText(this, "Сервис запущен", Toast.LENGTH_SHORT).show();
            handler.postDelayed(sendTask, INTERVAL_MS);
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        handler.removeCallbacks(sendTask); // прекращаем отправку
        running = false;
        Log.d(TAG, "onDestroy, отправлено сообщений: " + counter);
        Toast.makeText(this, "Сервис остановлен", Toast.LENGTH_SHORT).show();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
