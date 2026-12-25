package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final Context context;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private CountDownTimer gameTimer;
    private Runnable moleRunnable;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private boolean isGameRunning;
    private long deadline;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;
        for (ImageView view : moleViews) {
            Mole mole = new Mole(moles.size(), view);
            moles.add(mole);
            view.setOnClickListener(v -> {
                if (isGameRunning && mole.isVisible() && SystemClock.elapsedRealtime() < deadline) {
                    hideMole(); // Each appearance can only score once.
                    currentScore++;
                    updateScoreText();
                }
            });
        }
    }

    public void startGame() {
        if (isGameRunning) return;
        currentScore = 0;
        isGameRunning = true;
        deadline = SystemClock.elapsedRealtime() + GAME_DURATION;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override public void onTick(long millis) {
                timeRemaining = (int) ((millis + 999) / 1000);
                timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
            }

            @Override public void onFinish() {
                stopGame();
                context.startActivity(new Intent(context, PlayerActivity.class)
                        .putExtra(PlayerActivity.EXTRA_SCORE, currentScore));
                ((Activity) context).finish();
            }
        }.start();
    }

    private void startMoleLoop() {
        moleRunnable = () -> {
            if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline) return;
            hideMole();
            int next;
            do {
                next = random.nextInt(moles.size());
            } while (next == currentMoleIndex);
            showMole(next);
            moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
        };
        moleHandler.post(moleRunnable);
    }

    public void stopGame() {
        isGameRunning = false;
        if (gameTimer != null) gameTimer.cancel();
        stopMoleLoop();
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) moles.get(currentMoleIndex).setVisible(false);
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }
}
