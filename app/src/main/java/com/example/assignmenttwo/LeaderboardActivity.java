package com.example.assignmenttwo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class LeaderboardActivity extends Activity {
    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_leaderboard);
        Leaderboard board = Leaderboard.getInstance();
        board.load(this);
        ArrayList<Player> players = board.getLeaderboard();
        int[][] rows = {
            {R.id.iv_leaderboard_avatar1, R.id.tv_leaderboard_name1, R.id.tv_leaderboard_score1},
            {R.id.iv_leaderboard_avatar2, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_score2},
            {R.id.iv_leaderboard_avatar3, R.id.tv_leaderboard_name3, R.id.tv_leaderboard_score3},
            {R.id.iv_leaderboard_avatar4, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_score4},
            {R.id.iv_leaderboard_avatar5, R.id.tv_leaderboard_name5, R.id.tv_leaderboard_score5},
        };
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            ImageView avatar = findViewById(rows[i][0]);
            TextView name = findViewById(rows[i][1]);
            TextView score = findViewById(rows[i][2]);
            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.scored, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
