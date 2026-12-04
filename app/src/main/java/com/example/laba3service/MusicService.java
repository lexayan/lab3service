package com.example.laba3service;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

/**
 * Сервис из основной части работы: воспроизводит музыку в фоне,
 * пока его не остановят кнопкой Stop service.
 */
public class MusicService extends Service {

    private static final String TAG = "MusicService";
    private MediaPlayer player;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate");
        player = MediaPlayer.create(this, R.raw.music);
        player.setLooping(true);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand, startId = " + startId);
        if (!player.isPlaying()) {
            player.start();
            Toast.makeText(this, "Music service started", Toast.LENGTH_SHORT).show();
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        Log.d(TAG, "onDestroy");
        if (player != null) {
            player.stop();
            player.release();
            player = null;
        }
        Toast.makeText(this, "Music service stopped", Toast.LENGTH_SHORT).show();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null; // сервис не поддерживает привязку
    }
}
