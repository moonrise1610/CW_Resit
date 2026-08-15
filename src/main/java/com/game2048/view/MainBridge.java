package com.game2048.view;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public final class MainBridge {

    private MainBridge() {}

    public static void restartToGame(Stage primaryStage) {
        Group gameRoot = new Group();
        Scene gameScene = new Scene(gameRoot, 900, 900, Color.rgb(250, 248, 239));

        Group endgameRoot = new Group();
        Scene endGameScene = new Scene(endgameRoot, 900, 900, Color.rgb(250, 248, 239));

        primaryStage.setScene(gameScene);

        GameScene game = new GameScene();
        game.game(gameScene, gameRoot, primaryStage, endGameScene, endgameRoot);

        gameRoot.setFocusTraversable(true);
        gameRoot.requestFocus();
    }

    public static void returnToWelcome(Stage primaryStage) {
        WelcomeScene welcomeScene = new WelcomeScene();
        welcomeScene.show(primaryStage);
    }
}