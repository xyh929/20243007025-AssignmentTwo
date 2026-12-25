package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

public class Player {
    static final int[] AVATARS = {
        R.drawable.img_grey_mole,
        R.drawable.img_blue_mole,
        R.drawable.img_orange_mole,
        R.drawable.img_green_mole,
        R.drawable.img_purple_mole,
        R.drawable.img_pink_mole
    };
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    final int colour;

    public Player(String name, Drawable avatar, int score) {
        this(name, avatar, score, 0);
    }

    Player(String name, Drawable avatar, int score, int colour) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
        this.colour = colour;
    }

    public String getPlayerName() { return playerName; }
    public Drawable getPlayerAvatar() { return playerAvatar; }
    public int getPlayerScore() { return playerScore; }
}
