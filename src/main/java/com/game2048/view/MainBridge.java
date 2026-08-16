package com.game2048.view;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * Controller/bridge that controls scene transitions.
 * Switching between the Welcome view, active GameScene, and EndGame screens.
 */
public final class MainBridge {

    private MainBridge() {}

    /**
     * Give fresh game board and bring the primary stage to active gameplay.
     *
     * @param primaryStage The stage on which the game scene is set.
     */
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

    /**
     * Bring the application back to the WelcomeScene view.
     *
     * @param primaryStage The stage to show the welcome screen on
     */
    public static void returnToWelcome(Stage primaryStage) {
        WelcomeScene welcomeScene = new WelcomeScene();
        welcomeScene.show(primaryStage);
    }
}