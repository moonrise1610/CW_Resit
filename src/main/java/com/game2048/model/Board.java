package com.game2048.model;

import com.game2048.view.TextMaker;
import javafx.scene.Group;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents the game grid and core game logic, handling tile movements,
 * merges, random tile generation, and win/loss state evaluations.
 */

public class Board {
    private static int n = 4;
    private static final int DISTANCE_BETWEEN_CELLS = 10;
    private static final int HEIGHT = 700;
    private static double length = (HEIGHT - ((n + 1) * DISTANCE_BETWEEN_CELLS)) / (double) n;

    private final Cell[][] cells = new Cell[n][n];
    private final Random random = new Random();
    private long score = 0;
    private boolean won = false;

    public static void setN(int number) {
        n = number;
        length = (HEIGHT - ((n + 1) * DISTANCE_BETWEEN_CELLS)) / (double) n;
    }

    public static double getLength() {
        return length;
    }

    public static int getN() {
        return n;
    }

    public static int getDistanceBetweenCells() {
        return DISTANCE_BETWEEN_CELLS;
    }

    public Cell[][] getCells() {
        return cells;
    }

    public long getScore() {
        return score;
    }

    public void setScore(long score) {
        this.score = score;
    }

    public void resetScore() {
        this.score = 0;
    }

    public boolean isWon() {
        return won;
    }

    public void setWon(boolean won) {
        this.won = won;
    }

    public boolean hasReached2048() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cells[i][j].getNumber() >= 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame(Group root) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cells[i][j].getTextClass() != null) {
                    root.getChildren().remove(cells[i][j].getTextClass());
                    cells[i][j].getTextClass().setText("0");
                }
                cells[i][j].setColorByNumber(0);
                cells[i][j].setModify(false);
            }
        }
        resetScore();
        this.won = false;
        randomFillNumber(root);
        randomFillNumber(root);
    }

    public void initializeBoard(Group root) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cells[i][j] = new Cell((j) * length + (j + 1) * DISTANCE_BETWEEN_CELLS,
                        (i) * length + (i + 1) * DISTANCE_BETWEEN_CELLS, length, root);
            }
        }
        resetScore();
        this.won = false;
        randomFillNumber(root);
        randomFillNumber(root);
    }

    public void randomFillNumber(Group root) {
        List<Cell> emptyList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cells[i][j].getNumber() == 0) {
                    emptyList.add(cells[i][j]);
                }
            }
        }

        if (emptyList.isEmpty()) {
            return;
        }

        Cell target = emptyList.get(random.nextInt(emptyList.size()));
        String numberString = (random.nextInt(10) == 0) ? "4" : "2"; // 90% chance of 2, 10% chance of 4

        Text text = TextMaker.getSingleInstance().madeText(numberString, target.getX(), target.getY(), root);
        target.setTextClass(text);
    }

    public int haveEmptyCell() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cells[i][j].getNumber() == 0) return 1;
            }
        }
        return -1;
    }

    private int passDestination(int i, int j, char direct) {
        int coordinate = j;
        if (direct == 'l') {
            for (int k = j - 1; k >= 0; k--) {
                if (cells[i][k].getNumber() != 0) {
                    coordinate = k + 1;
                    break;
                } else if (k == 0) {
                    coordinate = 0;
                }
            }
            return coordinate;
        }
        if (direct == 'r') {
            for (int k = j + 1; k <= n - 1; k++) {
                if (cells[i][k].getNumber() != 0) {
                    coordinate = k - 1;
                    break;
                } else if (k == n - 1) {
                    coordinate = n - 1;
                }
            }
            return coordinate;
        }
        coordinate = i;
        if (direct == 'd') {
            for (int k = i + 1; k <= n - 1; k++) {
                if (cells[k][j].getNumber() != 0) {
                    coordinate = k - 1;
                    break;
                } else if (k == n - 1) {
                    coordinate = n - 1;
                }
            }
            return coordinate;
        }
        if (direct == 'u') {
            for (int k = i - 1; k >= 0; k--) {
                if (cells[k][j].getNumber() != 0) {
                    coordinate = k + 1;
                    break;
                } else if (k == 0) {
                    coordinate = 0;
                }
            }
            return coordinate;
        }
        return -1;
    }

    public void moveLeft() {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n; j++) {
                moveHorizontally(i, j, passDestination(i, j, 'l'), -1);
            }
            for (int j = 0; j < n; j++) {
                cells[i][j].setModify(false);
            }
        }
    }

    public void moveRight() {
        for (int i = 0; i < n; i++) {
            for (int j = n - 1; j >= 0; j--) {
                moveHorizontally(i, j, passDestination(i, j, 'r'), 1);
            }
            for (int j = 0; j < n; j++) {
                cells[i][j].setModify(false);
            }
        }
    }

    public void moveUp() {
        for (int j = 0; j < n; j++) {
            for (int i = 1; i < n; i++) {
                moveVertically(i, j, passDestination(i, j, 'u'), -1);
            }
            for (int i = 0; i < n; i++) {
                cells[i][j].setModify(false);
            }
        }
    }

    public void moveDown() {
        for (int j = 0; j < n; j++) {
            for (int i = n - 1; i >= 0; i--) {
                moveVertically(i, j, passDestination(i, j, 'd'), 1);
            }
            for (int i = 0; i < n; i++) {
                cells[i][j].setModify(false);
            }
        }
    }

    private boolean isValidDesH(int i, int j, int des, int sign) {
        if (des + sign < n && des + sign >= 0) {
            return cells[i][des + sign].getNumber() == cells[i][j].getNumber()
                    && !cells[i][des + sign].getModify()
                    && cells[i][des + sign].getNumber() != 0;
        }
        return false;
    }

    private void moveHorizontally(int i, int j, int des, int sign) {
        if (isValidDesH(i, j, des, sign)) {
            cells[i][j].adder(cells[i][des + sign]);
            cells[i][des + sign].setModify(true);
        } else if (des != j) {
            cells[i][j].changeCell(cells[i][des]);
        }
    }

    private boolean isValidDesV(int i, int j, int des, int sign) {
        if (des + sign < n && des + sign >= 0) {
            return cells[des + sign][j].getNumber() == cells[i][j].getNumber()
                    && !cells[des + sign][j].getModify()
                    && cells[des + sign][j].getNumber() != 0;
        }
        return false;
    }

    private void moveVertically(int i, int j, int des, int sign) {
        if (isValidDesV(i, j, des, sign)) {
            cells[i][j].adder(cells[des + sign][j]);
            cells[des + sign][j].setModify(true);
        } else if (des != i) {
            cells[i][j].changeCell(cells[des][j]);
        }
    }

    private boolean haveSameNumberNearly(int i, int j) {
        if (i < n - 1 && cells[i + 1][j].getNumber() == cells[i][j].getNumber()) return true;
        if (j < n - 1 && cells[i][j + 1].getNumber() == cells[i][j].getNumber()) return true;
        return false;
    }

    public boolean canNotMove() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cells[i][j].getNumber() == 0 || haveSameNumberNearly(i, j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void sumCellNumbersToScore() {
        score = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                score += cells[i][j].getNumber();
            }
        }
    }
}