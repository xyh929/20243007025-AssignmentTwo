package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class PlayerActivity extends Activity {
    static final String EXTRA_SCORE = "score";
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private final Leaderboard leaderboardInstance = Leaderboard.getInstance();

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_player);
        leaderboardInstance.load(this);
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
        findViewById(R.id.submit).setOnClickListener(this::onclickSubmit);
    }

    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.required));
            return;
        }
        int colour = rg_avatar.indexOfChild(findViewById(rg_avatar.getCheckedRadioButtonId()));
        if (colour < 0) {
            Toast.makeText(this, R.string.choose, Toast.LENGTH_SHORT).show();
            return;
        }
        view.setEnabled(false);
        leaderboardInstance.updateLeaderboard(new Player(name,
                getApplicationContext().getDrawable(Player.AVATARS[colour]), finalScore, colour));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
