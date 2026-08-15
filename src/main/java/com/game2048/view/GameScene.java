package com.game2048.view;

import com.game2048.model.Board;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GameScene {
    private final Board board = new Board();
    private Text scoreValueText;

    public static void setN(int number) {
        Board.setN(number);
    }

    public static double getLENGTH() {
        return Board.getLength();
    }

    public void game(Scene gameScene, Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        board.initializeBoard(root);
        createScoreBoard(root);

        //initial two tiles
        board.randomFillNumber(root);
        board.randomFillNumber(root);

        gameScene.addEventHandler(KeyEvent.KEY_PRESSED, event -> handleKeyPress(event, root, primaryStage, endGameScene, endGameRoot));
    }

    private void createScoreBoard(Group root) {
        double boardWidth = Board.getLength() * Board.getN();
        double panelX = boardWidth + 80;
        double panelY = 80;

        //score card
        Rectangle scoreBox = new Rectangle(panelX, panelY, 140, 80);
        scoreBox.setArcWidth(15);
        scoreBox.setArcHeight(15);
        scoreBox.setFill(Color.rgb(187, 173, 160));
        root.getChildren().add(scoreBox);

        //score title
        Text scoreTitle = new Text("SCORE");
        scoreTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        scoreTitle.setFill(Color.rgb(238, 228, 218));
        scoreTitle.relocate(panelX + 40, panelY + 12);
        root.getChildren().add(scoreTitle);

        //score value
        scoreValueText = new Text("0");
        scoreValueText.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        scoreValueText.setFill(Color.WHITE);
        scoreValueText.relocate(panelX + 55, panelY + 40);
        root.getChildren().add(scoreValueText);
    }

    private void handleKeyPress(KeyEvent event, Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        KeyCode code = event.getCode();
        boolean moved = false;

        if (code == KeyCode.DOWN || code == KeyCode.S) {
            board.moveDown();
            moved = true;
        } else if (code == KeyCode.UP || code == KeyCode.W) {
            board.moveUp();
            moved = true;
        } else if (code == KeyCode.LEFT || code == KeyCode.A) {
            board.moveLeft();
            moved = true;
        } else if (code == KeyCode.RIGHT || code == KeyCode.D){
            board.moveRight();
            moved = true;
        }

        if (!moved) {
            return;
        }

        board.sumCellNumbersToScore();
        scoreValueText.setText(String.valueOf(board.getScore()));

        int emptyState = board.haveEmptyCell();
        if (emptyState == 1) {
            board.randomFillNumber(root);
        } else if (emptyState == -1) {
            triggerGameOver(root, primaryStage, endGameScene, endGameRoot);
        }
    }

    private void triggerGameOver(Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        primaryStage.setScene(endGameScene);
        EndGame.getInstance().endGameShow(endGameScene, endGameRoot, primaryStage, board.getScore());
        root.getChildren().clear();
        board.resetScore();
    }
}