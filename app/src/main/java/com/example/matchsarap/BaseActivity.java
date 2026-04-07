package com.example.matchsarap;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean musicOn = prefs.getBoolean("music", true);
        if (musicOn) {
            music_manager.resume();
        }
    }
}