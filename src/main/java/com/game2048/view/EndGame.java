package com.game2048.view;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class EndGame {
    private static EndGame singleInstance = null;

    private EndGame() {}

    public static EndGame getInstance() {
        if (singleInstance == null) {
            singleInstance = new EndGame();
        }
        return singleInstance;
    }

    public void endGameShow(Scene endGameScene, Group root, Stage primaryStage, long score) {
        root.getChildren().clear();

        // Full screen backdrop
        Rectangle fullBackdrop = new Rectangle(900, 900);
        fullBackdrop.setFill(Color.rgb(250, 248, 239));

        // Center card
        Rectangle card = new Rectangle(520, 390);
        card.setFill(Color.rgb(238, 228, 218, 0.98));
        card.setArcWidth(20);
        card.setArcHeight(20);

        Text titleText = new Text("Game Over!");
        titleText.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        titleText.setFill(Color.rgb(119, 110, 101));

        Text scoreLabel = new Text("FINAL SCORE");
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        scoreLabel.setFill(Color.rgb(143, 122, 102));

        Text scoreValue = new Text(String.valueOf(score));
        scoreValue.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        scoreValue.setFill(Color.rgb(119, 110, 101));

        Button tryAgainBtn = new Button("Try Again");
        styleButton(tryAgainBtn, "#8f7a66", 130, 44);
        tryAgainBtn.setOnAction(e -> {
            root.getChildren().clear();
            MainBridge.restartToGame(primaryStage);
        });

        Button homeBtn = new Button("Home");
        styleButton(homeBtn, "#bbada0", 110, 44);
        homeBtn.setOnAction(e -> {
            root.getChildren().clear();
            MainBridge.returnToWelcome(primaryStage);
        });

        Button quitBtn = new Button("Quit");
        styleButton(quitBtn, "#e76f51", 100, 44);
        quitBtn.setOnAction(e -> primaryStage.close());

        HBox buttonBox = new HBox(12, tryAgainBtn, homeBtn, quitBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox contentBox = new VBox(20, titleText, scoreLabel, scoreValue, buttonBox);
        contentBox.setAlignment(Pos.CENTER);

        StackPane centerCardPane = new StackPane(card, contentBox);

        StackPane fullLayout = new StackPane(fullBackdrop, centerCardPane);
        fullLayout.setPrefSize(900, 900);
        fullLayout.setAlignment(Pos.CENTER);

        root.getChildren().add(fullLayout);
    }

    public void showWinOverlay(Group root, Runnable onKeepPlaying, Runnable onRestart, Stage primaryStage) {
        Rectangle fullBackdrop = new Rectangle(900, 900);
        fullBackdrop.setFill(Color.rgb(250, 248, 239, 0.90));

        Rectangle card = new Rectangle(540, 410);
        card.setFill(Color.rgb(237, 194, 46, 0.95));
        card.setArcWidth(20);
        card.setArcHeight(20);

        Text winTitle = new Text("You Win!");
        winTitle.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        winTitle.setFill(Color.WHITE);

        Text subText = new Text("You reached the 2048 tile!");
        subText.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        subText.setFill(Color.WHITE);

        Button keepPlayingBtn = new Button("Keep Going");
        styleButton(keepPlayingBtn, "#8f7a66", 120, 44);

        Button restartBtn = new Button("Restart");
        styleButton(restartBtn, "#bbada0", 110, 44);

        Button homeBtn = new Button("Home");
        styleButton(homeBtn, "#bbada0", 100, 44);

        Button quitBtn = new Button("Quit");
        styleButton(quitBtn, "#e76f51", 90, 44);
        quitBtn.setOnAction(e -> primaryStage.close());

        StackPane winDialog = new StackPane();

        keepPlayingBtn.setOnAction(e -> {
            root.getChildren().remove(winDialog);
            onKeepPlaying.run();
        });

        restartBtn.setOnAction(e -> {
            root.getChildren().remove(winDialog);
            onRestart.run();
        });

        homeBtn.setOnAction(e -> {
            root.getChildren().remove(winDialog);
            MainBridge.returnToWelcome(primaryStage);
        });

        HBox btnRow = new HBox(10, keepPlayingBtn, restartBtn, homeBtn, quitBtn);
        btnRow.setAlignment(Pos.CENTER);

        VBox winContent = new VBox(22, winTitle, subText, btnRow);
        winContent.setAlignment(Pos.CENTER);

        StackPane centerCard = new StackPane(card, winContent);

        winDialog.getChildren().addAll(fullBackdrop, centerCard);
        winDialog.setPrefSize(900, 900);
        winDialog.setAlignment(Pos.CENTER);

        root.getChildren().add(winDialog);
        winDialog.toFront();
    }

    private void styleButton(Button btn, String bgColor, double width, double height) {
        btn.setPrefWidth(width);
        btn.setPrefHeight(height);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        btn.setTextFill(Color.WHITE);
        btn.setFocusTraversable(false);
        btn.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8px; -fx-cursor: hand;");
    }
}