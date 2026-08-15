package com.game2048.model;

import java.io.*;

public final class ScoreManager {
    private static final String HIGH_SCORE_FILE = "highscore.dat";
    private static long highScore = 0;

    static {
        loadHighScore();
    }

    private ScoreManager() {}

    public static long getHighScore() {
        return highScore;
    }

    public static void checkAndSetHighScore(long currentScore) {
        if (currentScore > highScore) {
            highScore = currentScore;
            saveHighScore();
        }
    }

    private static void saveHighScore() {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(HIGH_SCORE_FILE))) {
            dos.writeLong(highScore);
        } catch (IOException e) {
            // Ignore if file cannot be saved
        }
    }

    private static void loadHighScore() {
        File file = new File(HIGH_SCORE_FILE);
        if (file.exists()) {
            try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
                highScore = dis.readLong();
            } catch (IOException e) {
                highScore = 0;
            }
        }
    }
}