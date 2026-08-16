package com.game2048.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreManagerTest {

    @Test
    @DisplayName("Should maintain or increase high score when current score is higher")
    void testHighScoreUpdateWhenHigher() {
        long currentHigh = ScoreManager.getHighScore();
        long newScore = currentHigh + 1000;

        ScoreManager.checkAndSetHighScore(newScore);

        assertEquals(newScore, ScoreManager.getHighScore(),
                "High score should update when a higher score is achieved.");
    }

    @Test
    @DisplayName("Should not decrease high score when current score is lower")
    void testHighScoreRemainsWhenLower() {
        long currentHigh = ScoreManager.getHighScore();
        long lowerScore = currentHigh > 50 ? currentHigh - 50 : 0;

        ScoreManager.checkAndSetHighScore(lowerScore);

        assertEquals(currentHigh, ScoreManager.getHighScore(),
                "High score should not decrease when current score is lower.");
    }
}
