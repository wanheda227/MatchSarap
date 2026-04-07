package com.example.matchsarap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageButton toggleMusic;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI Initialization
        Button btnPlay = findViewById(R.id.btn_play);
        Button btnLeaderboards = findViewById(R.id.btn_leaderboards);
        Button btnHowToPlay = findViewById(R.id.btn_how_to_play);
        Button btnSettings = findViewById(R.id.btn_settings);
        toggleMusic = findViewById(R.id.toggle_music);

        prefs = getSharedPreferences("settings", MODE_PRIVATE);

        // ✅ FORCE "ON" STATE UPON FRESH LAUNCH
        // This overwrites any previous "off" saved state so the app starts fresh
        prefs.edit().putBoolean("music", true).apply();

        // ✅ SET ICON TO "ON" (Volume Up)
        updateMusicIcon(true);

        // ✅ START THE AUDIO IMMEDIATELY
        music_manager.start(this);

        toggleMusic.setOnClickListener(v -> {
            // Check what the current state is
            boolean isCurrentlyOn = prefs.getBoolean("music", true);
            boolean newState = !isCurrentlyOn;

            // Save the toggle choice
            prefs.edit().putBoolean("music", newState).apply();

            // Update the button icon
            updateMusicIcon(newState);

            // Handle the music manager
            if (newState) {
                music_manager.start(this);
            } else {
                music_manager.pause();
            }
        });

        // Navigation (Simplified)
        btnPlay.setOnClickListener(v -> navigateTo(MainActivity2.class));
        btnLeaderboards.setOnClickListener(v -> navigateTo(LeaderboardsActivity.class));
        btnHowToPlay.setOnClickListener(v -> navigateTo(MainActivity3.class));
        btnSettings.setOnClickListener(v -> navigateTo(SettingsActivity.class));
    }

    private void updateMusicIcon(boolean musicOn) {
        // volume_up is the "ON" icon, volume_off is the "OFF" icon
        toggleMusic.setImageResource(
                musicOn ? R.drawable.ic_volume_up : R.drawable.ic_volume_off
        );
    }

    private void navigateTo(Class<?> targetClass) {
        Intent intent = new Intent(MainActivity.this, targetClass);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // When returning from another activity, check if the user had toggled it off
        boolean musicOn = prefs.getBoolean("music", true);
        updateMusicIcon(musicOn);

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