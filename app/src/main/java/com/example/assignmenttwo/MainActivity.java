package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        findViewById(R.id.play).setOnClickListener(v -> onClickPlay());
        findViewById(R.id.leaderboard).setOnClickListener(v -> onClickLeaderboard());
    }

    public void onClickPlay() {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard() {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
