package com.example.assignmenttwo;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

public class Leaderboard {
    private static final Leaderboard leaderboardInstance = new Leaderboard();
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences storage;

    private Leaderboard() {}

    public static Leaderboard getInstance() { return leaderboardInstance; }

    // Persist colour positions because Android resource IDs may change between builds.
    void load(Context context) {
        if (storage != null) return;
        Context app = context.getApplicationContext();
        storage = app.getSharedPreferences("scores", Context.MODE_PRIVATE);
        for (int i = 0; i < storage.getInt("count", 0); i++) {
            int colour = storage.getInt("colour" + i, 0);
            leaderboard.add(new Player(storage.getString("name" + i, ""),
                    app.getDrawable(Player.AVATARS[colour]), storage.getInt("score" + i, 0), colour));
        }
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        leaderboard.sort((a, b) -> Integer.compare(b.getPlayerScore(), a.getPlayerScore()));
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) leaderboard.remove(MAX_LEADERBOARD_SIZE);
        if (storage == null) return;
        SharedPreferences.Editor editor = storage.edit().putInt("count", leaderboard.size());
        for (int i = 0; i < leaderboard.size(); i++) {
            Player player = leaderboard.get(i);
            editor.putString("name" + i, player.getPlayerName())
                    .putInt("score" + i, player.getPlayerScore())
                    .putInt("colour" + i, player.colour);
        }
        editor.apply();
    }

    public ArrayList<Player> getLeaderboard() { return new ArrayList<>(leaderboard); }
}
