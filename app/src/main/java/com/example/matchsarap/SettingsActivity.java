package com.example.matchsarap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ToggleButton;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.view.LayoutInflater;
import android.view.View;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);

        ToggleButton toggleMusic = findViewById(R.id.settings_toggle_music);
        boolean musicOn = prefs.getBoolean("music", true);
        toggleMusic.setChecked(musicOn);
        toggleMusic.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("music", isChecked).apply();
            if (isChecked) {
                music_manager.resume();
            } else {
                music_manager.pause();
            }
        });

        Button btnHowToPlay = findViewById(R.id.btn_settings_how_to_play);
        btnHowToPlay.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, MainActivity3.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
        });

        // About App
        Button btnAbout = findViewById(R.id.btn_about);
        btnAbout.setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_about, null);
            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setView(dialogView)
                    .setCancelable(true)
                    .create();
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            dialogView.findViewById(R.id.btn_ok).setOnClickListener(v2 -> dialog.dismiss());
            dialog.show();


        });

        Button btnBack = findViewById(R.id.btn_back_settings);
        btnBack.setOnClickListener(v -> {
            finish();
        });



        // Credits
        Button btnCredits = findViewById(R.id.btn_credits);
        btnCredits.setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_credits, null);
            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setView(dialogView)
                    .setCancelable(true)
                    .create();
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            dialogView.findViewById(R.id.btn_ok).setOnClickListener(v2 -> dialog.dismiss());
            dialog.show();
        });

        // Exit App
        Button btnExit = findViewById(R.id.btn_exit);
        btnExit.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Exit App")
                        .setMessage("Are you sure you want to exit?")
                        .setCancelable(false)
                        .setPositiveButton("Yes", (dialog, which) -> {
                            music_manager.stop();
                            finishAffinity();
                        })
                        .setNegativeButton("No", null)
                        .show()
        );
    }
}