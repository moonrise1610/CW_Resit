package com.game2048.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testInitialBoardStateHasZeroScore() {
        assertEquals(0, board.getScore(), "New board score should start at 0");
    }

    @Test
    void testSetAndGetN() {
        Board.setN(4);
        assertEquals(4, Board.getN(), "Grid size N should equal 4");
    }


    @Test
    void testResetScore() {
        board.setScore(500);
        assertEquals(500, board.getScore(), "Score should be 500 before reset");

        board.resetScore();
        assertEquals(0, board.getScore(), "Score should reset back to 0");
    }

    @Test
    void testGetDistanceBetweenCells() {
        assertEquals(10, Board.getDistanceBetweenCells(), "Distance between cells should be 10");
    }
}