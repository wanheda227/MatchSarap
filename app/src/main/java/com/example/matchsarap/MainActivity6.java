package com.example.matchsarap;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.Locale;

public class MainActivity6 extends AppCompatActivity {

    private TextView tvScore, tvTimer;
    private int score = 0;
    private int secondsElapsed = 0;
    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private boolean timerRunning = false;
    private boolean isPaused = false;

    private CardView firstCard = null;
    private int firstCardIndex = -1;
    private boolean canFlip = true;

    private AlertDialog pauseDialog = null;

    private final int[] imageRes = {
            R.drawable.bagoong,
            R.drawable.karekare,
            R.drawable.bibingka,
            R.drawable.putobumbong,
            R.drawable.fries,
            R.drawable.sundae,
            R.drawable.dinuguan,
            R.drawable.puto,
            R.drawable.champorado,
            R.drawable.tuyo,
            R.drawable.kape,
            R.drawable.pandesal,
            R.drawable.lechon,
            R.drawable.mangtomas,
            R.drawable.lumpia,
            R.drawable.suka,
            R.drawable.kutsinta,
            R.drawable.yema,
            R.drawable.pancit,
            R.drawable.calamansi,
            R.drawable.itlognamaalat,
            R.drawable.kamatis,
            R.drawable.inasal,
            R.drawable.chickenoil,
            R.drawable.fishball,
            R.drawable.manongsauce,
            R.drawable.sisig,
            R.drawable.beer,
            R.drawable.biko,
            R.drawable.latik
    };

    private final int[][] deckTemplate = {
            {0, 0},  {1, 0},
            {2, 1},  {3, 1},
            {4, 2},  {5, 2},
            {6, 3},  {7, 3},
            {8, 4},  {9, 4},
            {10, 5}, {11, 5},
            {12, 6}, {13, 6},
            {14, 7}, {15, 7},
            {16, 8}, {17, 8},
            {18, 9}, {19, 9},
            {20, 10},{21, 10},
            {22, 11},{23, 11},
            {24, 12},{25, 12},
            {26, 13},{27, 13},
            {28, 14},{29, 14}
    };

    private final int[] cardImageIndex = new int[30];
    private final int[] pairIds = new int[30];
    private final boolean[] cardFlipped = new boolean[30];
    private final boolean[] cardMatched = new boolean[30];

    private CardView[] cards;
    private ImageView[] images;

    private final Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            if (isPaused) return;
            secondsElapsed++;
            int minutes = secondsElapsed / 60;
            int seconds = secondsElapsed % 60;
            tvTimer.setText(String.format(Locale.getDefault(), "%d:%02d", minutes, seconds));
            timerHandler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);

        tvScore = findViewById(R.id.tv_score);
        tvTimer = findViewById(R.id.tv_timer);

        cards = new CardView[]{
                findViewById(R.id.card_1),
                findViewById(R.id.card_2),
                findViewById(R.id.card_3),
                findViewById(R.id.card_4),
                findViewById(R.id.card_5),
                findViewById(R.id.card_6),
                findViewById(R.id.card_7),
                findViewById(R.id.card_8),
                findViewById(R.id.card_9),
                findViewById(R.id.card_10),
                findViewById(R.id.card_11),
                findViewById(R.id.card_12),
                findViewById(R.id.card_13),
                findViewById(R.id.card_14),
                findViewById(R.id.card_15),
                findViewById(R.id.card_16),
                findViewById(R.id.card_17),
                findViewById(R.id.card_18),
                findViewById(R.id.card_19),
                findViewById(R.id.card_20),
                findViewById(R.id.card_21),
                findViewById(R.id.card_22),
                findViewById(R.id.card_23),
                findViewById(R.id.card_24),
                findViewById(R.id.card_25),
                findViewById(R.id.card_26),
                findViewById(R.id.card_27),
                findViewById(R.id.card_28),
                findViewById(R.id.card_29),
                findViewById(R.id.card_30)
        };

        images = new ImageView[]{
                findViewById(R.id.img_1),
                findViewById(R.id.img_2),
                findViewById(R.id.img_3),
                findViewById(R.id.img_4),
                findViewById(R.id.img_5),
                findViewById(R.id.img_6),
                findViewById(R.id.img_7),
                findViewById(R.id.img_8),
                findViewById(R.id.img_9),
                findViewById(R.id.img_10),
                findViewById(R.id.img_11),
                findViewById(R.id.img_12),
                findViewById(R.id.img_13),
                findViewById(R.id.img_14),
                findViewById(R.id.img_15),
                findViewById(R.id.img_16),
                findViewById(R.id.img_17),
                findViewById(R.id.img_18),
                findViewById(R.id.img_19),
                findViewById(R.id.img_20),
                findViewById(R.id.img_21),
                findViewById(R.id.img_22),
                findViewById(R.id.img_23),
                findViewById(R.id.img_24),
                findViewById(R.id.img_25),
                findViewById(R.id.img_26),
                findViewById(R.id.img_27),
                findViewById(R.id.img_28),
                findViewById(R.id.img_29),
                findViewById(R.id.img_30)
        };

        shuffleAndAssign();

        for (int i = 0; i < cards.length; i++) {
            final int index = i;
            cards[i].setOnClickListener(v -> onCardClicked(index));
        }

        ImageButton btnPause = findViewById(R.id.btn_pause);
        btnPause.setOnClickListener(v -> showPauseDialog());
    }

    private void shuffleAndAssign() {
        java.util.List<int[]> deckList = new java.util.ArrayList<>(java.util.Arrays.asList(deckTemplate));
        java.util.Collections.shuffle(deckList);

        for (int i = 0; i < 30; i++) {
            cardImageIndex[i] = deckList.get(i)[0];
            pairIds[i] = deckList.get(i)[1];
            images[i].setImageResource(imageRes[cardImageIndex[i]]);
            images[i].setVisibility(View.GONE);
        }
    }

    private void onCardClicked(int index) {
        if (isPaused || !canFlip) return;
        if (cardFlipped[index] || cardMatched[index]) return;

        if (!timerRunning) {
            timerRunning = true;
            timerHandler.postDelayed(timerRunnable, 1000);
        }

        cardFlipped[index] = true;
        cards[index].setCardBackgroundColor(0xFFFFFFFF);
        images[index].setVisibility(View.VISIBLE);

        if (firstCard == null) {
            firstCard = cards[index];
            firstCardIndex = index;
        } else {
            canFlip = false;
            final int secondIndex = index;
            final int savedFirst = firstCardIndex;

            if (pairIds[savedFirst] == pairIds[secondIndex]) {
                timerHandler.postDelayed(() -> {
                    cardMatched[savedFirst] = true;
                    cardMatched[secondIndex] = true;
                    cards[savedFirst].setVisibility(View.INVISIBLE);
                    cards[secondIndex].setVisibility(View.INVISIBLE);
                    score += 100;
                    tvScore.setText(String.valueOf(score));
                    firstCard = null;
                    firstCardIndex = -1;
                    canFlip = true;
                    checkWin();
                }, 600);
            } else {
                timerHandler.postDelayed(() -> {
                    cardFlipped[savedFirst] = false;
                    cardFlipped[secondIndex] = false;
                    cards[savedFirst].setCardBackgroundColor(0xFF78CBE4);
                    cards[secondIndex].setCardBackgroundColor(0xFF78CBE4);
                    images[savedFirst].setVisibility(View.GONE);
                    images[secondIndex].setVisibility(View.GONE);
                    firstCard = null;
                    firstCardIndex = -1;
                    canFlip = true;
                }, 800);
            }
        }
    }

    private void checkWin() {
        for (boolean matched : cardMatched) {
            if (!matched) return;
        }
        timerHandler.removeCallbacks(timerRunnable);
        showWinDialog();
    }

    private void showPauseDialog() {
        isPaused = true;
        canFlip = false;
        timerHandler.removeCallbacks(timerRunnable);

        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_pause, null);

        Button btnResume  = dialogView.findViewById(R.id.btn_resume);
        Button btnRestart = dialogView.findViewById(R.id.btn_restart);
        Button btnQuit    = dialogView.findViewById(R.id.btn_quit);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        builder.setCancelable(false);
        pauseDialog = builder.create();
        if (pauseDialog.getWindow() != null) {
            pauseDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnResume.setOnClickListener(v -> {
            pauseDialog.dismiss();
            pauseDialog = null;
            isPaused = false;
            canFlip = true;
            if (timerRunning) {
                timerHandler.postDelayed(timerRunnable, 1000);
            }
        });

        btnRestart.setOnClickListener(v -> {
            pauseDialog.dismiss();
            pauseDialog = null;
            timerHandler.removeCallbacks(timerRunnable);
            Intent intent = getIntent();
            finish();
            startActivity(intent);
        });

        btnQuit.setOnClickListener(v -> {
            pauseDialog.dismiss();
            pauseDialog = null;
            timerHandler.removeCallbacks(timerRunnable);
            Intent intent = new Intent(MainActivity6.this, MainActivity2.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
            finish();
        });

        pauseDialog.show();
    }

    private void showWinDialog() {
        int minutes = secondsElapsed / 60;
        int seconds = secondsElapsed % 60;
        String timeFormatted = String.format(Locale.getDefault(), "%d:%02d", minutes, seconds);

        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_win_hard, null);

        TextView tvDialogScore = dialogView.findViewById(R.id.tv_dialog_score);
        TextView tvDialogTime  = dialogView.findViewById(R.id.tv_dialog_time);
        Button btnRestart      = dialogView.findViewById(R.id.btn_restart);
        Button btnBack         = dialogView.findViewById(R.id.btn_back);

        tvDialogScore.setText(String.valueOf(score));
        tvDialogTime.setText(timeFormatted);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        builder.setCancelable(false);
        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnRestart.setOnClickListener(v -> {
            dialog.dismiss();
            Intent intent = getIntent();
            finish();
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> {
            dialog.dismiss();
            Intent intent = new Intent(MainActivity6.this, MainActivity2.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(intent);
            finish();
        });

        dialog.show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (timerRunning && !isPaused) {
            isPaused = true;
            canFlip = false;
            timerHandler.removeCallbacks(timerRunnable);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        timerHandler.removeCallbacks(timerRunnable);
    }
}