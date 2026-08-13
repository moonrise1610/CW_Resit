package com.game2048.view;

import com.game2048.model.Board;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GameScene {
    private final Board board = new Board();

    public static void setN(int number) {
        Board.setN(number);
    }

    public static double getLENGTH() {
        return Board.getLength();
    }

    public void game(Scene gameScene, Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        board.initializeBoard(root);

        Text text = new Text();
        root.getChildren().add(text);
        text.setText("SCORE :");
        text.setFont(Font.font(30));
        text.relocate(750, 100);

        Text scoreText = new Text();
        root.getChildren().add(scoreText);
        scoreText.setFont(Font.font(20));
        scoreText.relocate(750, 150);
        scoreText.setText("0");

        board.randomFillNumber(root);
        board.randomFillNumber(root);

        gameScene.addEventHandler(KeyEvent.KEY_PRESSED, key -> {
            Platform.runLater(() -> {
                if (key.getCode() == KeyCode.DOWN) {
                    board.moveDown();
                } else if (key.getCode() == KeyCode.UP) {
                    board.moveUp();
                } else if (key.getCode() == KeyCode.LEFT) {
                    board.moveLeft();
                } else if (key.getCode() == KeyCode.RIGHT) {
                    board.moveRight();
                }

                board.sumCellNumbersToScore();
                scoreText.setText(board.getScore() + "");

                int haveEmptyCell = board.haveEmptyCell();
                if (haveEmptyCell == -1) {
                    if (board.canNotMove()) {
                        primaryStage.setScene(endGameScene);
                        EndGame.getInstance().endGameShow(endGameScene, endGameRoot, primaryStage, board.getScore());
                        root.getChildren().clear();
                        board.resetScore();
                    }
                } else if (haveEmptyCell == 1) {
                    board.randomFillNumber(root);
                }
            });
        });
    }
}
