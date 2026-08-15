package com.game2048.view;

import com.game2048.model.Board;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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
        createPauseOverlay(root);

        gameScene.addEventHandler(KeyEvent.KEY_PRESSED, event -> handleKeyPress(event, root, primaryStage, endGameScene, endGameRoot));
    }

    private void createScoreBoard(Group root) {
        double boardWidth = Board.getLength() * Board.getN();
        double panelX = boardWidth + 80;
        double panelY = 80;

        // Score background card
        Rectangle scoreBox = new Rectangle(panelX, panelY, 140, 80);
        scoreBox.setArcWidth(15);
        scoreBox.setArcHeight(15);
        scoreBox.setFill(Color.rgb(187, 173, 160));
        root.getChildren().add(scoreBox);

        // Score Title
        Text scoreTitle = new Text("SCORE");
        scoreTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        scoreTitle.setFill(Color.rgb(238, 228, 218));
        scoreTitle.relocate(panelX + 40, panelY + 12);
        root.getChildren().add(scoreTitle);

        // Score Value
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

        // Restart Button
        Button restartBtn = new Button("Restart");
        styleButton(restartBtn, "#8f7a66");
        restartBtn.setOnAction(e -> handleRestart(root));

        // Pause/Resume Button
        pauseButton = new Button("Pause");
        styleButton(pauseButton, "#8f7a66");
        pauseButton.setOnAction(e -> togglePause());

        buttonBox.getChildren().addAll(restartBtn, pauseButton);
        root.getChildren().add(buttonBox);
    }

    private void createPauseOverlay(Group root) {
        double boardSize = Board.getLength() * Board.getN();

        Rectangle dimBackground = new Rectangle(boardSize + 30, boardSize + 30);
        dimBackground.setFill(Color.rgb(238, 228, 218, 0.75));
        dimBackground.setArcWidth(15);
        dimBackground.setArcHeight(15);

        Text pauseText = new Text("PAUSED");
        pauseText.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        pauseText.setFill(Color.rgb(119, 110, 101));

        pauseOverlay = new StackPane(dimBackground, pauseText);
        pauseOverlay.setLayoutX(0);
        pauseOverlay.setLayoutY(0);
        pauseOverlay.setAlignment(Pos.CENTER);
        pauseOverlay.setVisible(false);

        root.getChildren().add(pauseOverlay);
    }

    private void styleButton(Button btn, String bgColor) {
        btn.setPrefWidth(140);
        btn.setPrefHeight(40);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        btn.setTextFill(Color.WHITE);
        btn.setFocusTraversable(false); // Prevents buttons from stealing keyboard arrow-key focus
        btn.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8px; -fx-cursor: hand;");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #9f8b77; -fx-background-radius: 8px; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8px; -fx-cursor: hand;"));
    }

    private void togglePause() {
        isPaused = !isPaused;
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
        // Ignore movement if game is paused
        if (isPaused) {
            if (event.getCode() == KeyCode.P || event.getCode() == KeyCode.ESCAPE) {
                togglePause();
            }
            return;
        }

        // Shortcut: P or ESC to pause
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