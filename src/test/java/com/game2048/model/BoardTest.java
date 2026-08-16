package com.game2048.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        Board.setN(4);
    }

    @Test
    @DisplayName("Initial grid dimension should default to 4x4")
    void testBoardDimension() {
        assertEquals(4, Board.getN(), "Default board size should be 4x4.");
        assertNotNull(board.getCells(), "Cells matrix should be initialized.");
        assertEquals(4, board.getCells().length, "Cell array row length should be 4.");
    }

    @Test
    @DisplayName("Dynamic dimension setter updates N correctly")
    void testSetN() {
        Board.setN(5);
        assertEquals(5, Board.getN(), "Board dimension should update to 5.");

        // Reset back to standard 4x4
        Board.setN(4);
    }

    @Test
    @DisplayName("Score reset should set score to zero")
    void testResetScore() {
        board.setScore(2048);
        assertEquals(2048, board.getScore());

        board.resetScore();
        assertEquals(0, board.getScore(), "Reset score should reset the board score to 0.");
    }

    @Test
    @DisplayName("Initial game win state should be false")
    void testInitialWinState() {
        assertFalse(board.isWon(), "Newly created board must have won status set to false.");
    }

    @Test
    @DisplayName("Win state mutator works as expected")
    void testSetWon() {
        board.setWon(true);
        assertTrue(board.isWon(), "isWon() should reflect setWon(true).");
    }
}