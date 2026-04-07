package com.example.matchsarap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPlay = findViewById(R.id.btn_play);
        Button btnLeaderboards = findViewById(R.id.btn_leaderboards);
        Button btnHowToPlay = findViewById(R.id.btn_how_to_play);

        btnPlay.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
        });

        btnLeaderboards.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LeaderboardsActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
        });

        btnHowToPlay.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity3.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
        });

        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean musicOn = prefs.getBoolean("music", true);

        ToggleButton toggleMusic = findViewById(R.id.toggle_music);
        toggleMusic.setChecked(musicOn);

        if (musicOn) {
            music_manager.start(this);
        }

        toggleMusic.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("music", isChecked).apply();
            if (isChecked) {
                music_manager.start(this);
            } else {
                music_manager.pause();
            }
        });

        Button btnSettings = findViewById(R.id.btn_settings);
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean musicOn = prefs.getBoolean("music", true);
        if (musicOn) {
            music_manager.resume();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            music_manager.stop();
        }
    }

}