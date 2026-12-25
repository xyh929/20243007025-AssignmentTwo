package com.example.assignmenttwo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import java.util.ArrayList;

public class GameActivity extends Activity {
    private GameLogic gameLogic;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_game);
        int[] ids = {
            R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
            R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
            R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09,
        };
        ArrayList<ImageView> views = new ArrayList<>();
        for (int id : ids) views.add(findViewById(id));
        gameLogic = new GameLogic(this, views, findViewById(R.id.tv_score_text),
                findViewById(R.id.tv_timer_text));
    }

    @Override
    protected void onStart() {
        super.onStart();
        gameLogic.startGame();
    }

    @Override
    protected void onStop() {
        gameLogic.stopGame();
        super.onStop();
    }
}
