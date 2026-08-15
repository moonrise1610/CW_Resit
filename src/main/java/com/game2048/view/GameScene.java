package com.game2048.view;

import com.game2048.model.Board;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GameScene {
    private final Board board = new Board();
    private Text scoreValueText;
    private boolean isPaused = false;
    private StackPane pauseOverlay;
    private Button pauseButton;
    private Text pauseScoreValue;

    public static void setN(int number) {
        Board.setN(number);
    }

    public static double getLENGTH() {
        return Board.getLength();
    }

    public void game(Scene gameScene, Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        board.initializeBoard(root);
        createScoreBoard(root);
        createControlButtons(root);
        createPauseOverlay(root, primaryStage);

        gameScene.addEventHandler(KeyEvent.KEY_PRESSED, event -> handleKeyPress(event, root, primaryStage, endGameScene, endGameRoot));
    }

    private void createScoreBoard(Group root) {
        double boardWidth = Board.getLength() * Board.getN();
        double panelX = boardWidth + 80;
        double panelY = 80;

        Rectangle scoreBox = new Rectangle(panelX, panelY, 140, 80);
        scoreBox.setArcWidth(15);
        scoreBox.setArcHeight(15);
        scoreBox.setFill(Color.rgb(187, 173, 160));
        root.getChildren().add(scoreBox);

        Text scoreTitle = new Text("SCORE");
        scoreTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        scoreTitle.setFill(Color.rgb(238, 228, 218));
        scoreTitle.relocate(panelX + 40, panelY + 12);
        root.getChildren().add(scoreTitle);

        scoreValueText = new Text("0");
        scoreValueText.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        scoreValueText.setFill(Color.WHITE);
        scoreValueText.relocate(panelX + 55, panelY + 40);
        root.getChildren().add(scoreValueText);
    }

    private void createControlButtons(Group root) {
        double boardWidth = Board.getLength() * Board.getN();
        double panelX = boardWidth + 80;

        VBox buttonBox = new VBox(15);
        buttonBox.setLayoutX(panelX);
        buttonBox.setLayoutY(190);

        Button restartBtn = new Button("Restart");
        styleButton(restartBtn, "#bbada0", 140, 40);
        restartBtn.setOnAction(e -> handleRestart(root));

        pauseButton = new Button("Pause");
        styleButton(pauseButton, "#8f7a66", 140, 40);
        pauseButton.setOnAction(e -> togglePause());

        buttonBox.getChildren().addAll(restartBtn, pauseButton);
        root.getChildren().add(buttonBox);
    }

    private void createPauseOverlay(Group root, Stage primaryStage) {
        // Full screen backdrop
        Rectangle fullBackdrop = new Rectangle(900, 900);
        fullBackdrop.setFill(Color.rgb(250, 248, 239, 0.90));

        // Center card
        Rectangle card = new Rectangle(500, 380);
        card.setFill(Color.rgb(238, 228, 218, 0.98));
        card.setArcWidth(20);
        card.setArcHeight(20);

        Text pauseTitle = new Text("Game Paused");
        pauseTitle.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        pauseTitle.setFill(Color.rgb(119, 110, 101));

        Text scoreLabel = new Text("CURRENT SCORE");
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        scoreLabel.setFill(Color.rgb(143, 122, 102));

        pauseScoreValue = new Text("0");
        pauseScoreValue.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        pauseScoreValue.setFill(Color.rgb(119, 110, 101));

        Button resumeBtn = new Button("Resume");
        styleButton(resumeBtn, "#8f7a66", 130, 44);
        resumeBtn.setOnAction(e -> togglePause());

        Button restartBtn = new Button("Restart");
        styleButton(restartBtn, "#bbada0", 130, 44);
        restartBtn.setOnAction(e -> handleRestart(root));

        Button quitBtn = new Button("Quit");
        styleButton(quitBtn, "#e76f51", 110, 44);
        quitBtn.setOnAction(e -> primaryStage.close());

        HBox buttonRow = new HBox(15, resumeBtn, restartBtn, quitBtn);
        buttonRow.setAlignment(Pos.CENTER);

        VBox contentBox = new VBox(20, pauseTitle, scoreLabel, pauseScoreValue, buttonRow);
        contentBox.setAlignment(Pos.CENTER);

        StackPane centerCardPane = new StackPane(card, contentBox);

        pauseOverlay = new StackPane(fullBackdrop, centerCardPane);
        pauseOverlay.setPrefSize(900, 900);
        pauseOverlay.setLayoutX(0);
        pauseOverlay.setLayoutY(0);
        pauseOverlay.setAlignment(Pos.CENTER);
        pauseOverlay.setVisible(false);

        root.getChildren().add(pauseOverlay);
    }

    private void styleButton(Button btn, String bgColor, double width, double height) {
        btn.setPrefWidth(width);
        btn.setPrefHeight(height);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        btn.setTextFill(Color.WHITE);
        btn.setFocusTraversable(false);
        btn.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8px; -fx-cursor: hand;");
    }

    private void togglePause() {
        isPaused = !isPaused;
        if (isPaused) {
            pauseScoreValue.setText(String.valueOf(board.getScore()));
            pauseOverlay.toFront(); // Places overlay above all tile numbers
        }
        pauseOverlay.setVisible(isPaused);
        pauseButton.setText(isPaused ? "Resume" : "Pause");
    }

    private void handleRestart(Group root) {
        if (isPaused) {
            togglePause();
        }
        board.restartGame(root);
        scoreValueText.setText("0");
    }

    private void handleKeyPress(KeyEvent event, Group root, Stage primaryStage, Scene endGameScene, Group endGameRoot) {
        if (isPaused) {
            if (event.getCode() == KeyCode.P || event.getCode() == KeyCode.ESCAPE) {
                togglePause();
            }
            return;
        }

        if (event.getCode() == KeyCode.P || event.getCode() == KeyCode.ESCAPE) {
            togglePause();
            return;
        }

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
        } else if (code == KeyCode.RIGHT || code == KeyCode.D) {
            board.moveRight();
            moved = true;
        }

        if (!moved) {
            return;
        }

        board.sumCellNumbersToScore();
        scoreValueText.setText(String.valueOf(board.getScore()));

        // Check for 2048 Victory
        if (!board.isWon() && board.hasReached2048()) {
            board.setWon(true);
            EndGame.getInstance().showWinOverlay(
                    root,
                    () -> {},
                    () -> handleRestart(root),
                    primaryStage
            );
        }

        // Check for Game Over
        int emptyState = board.haveEmptyCell();
        if (emptyState == 1) {
            board.randomFillNumber(root);
        } else if (emptyState == -1 && board.canNotMove()) {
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