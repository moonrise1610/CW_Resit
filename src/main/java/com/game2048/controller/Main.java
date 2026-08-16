package com.game2048.controller;

import com.game2048.view.WelcomeScene;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Scanner;

/**
 * Main entry point for the application.
 * Launches the primary stage and initializes the WelcomeScene.
 */

public class Main extends Application {
    static final int WIDTH = 900;
    static final int HEIGHT = 900;
    private Group gameRoot = new Group();
    private Scene gameScene = new Scene(gameRoot, WIDTH, HEIGHT, Color.rgb(250, 248, 239));
    private static Scanner input = new Scanner(System.in);

    public void setGameScene(Scene gameScene) {
        this.gameScene = gameScene;
    }

    public void setGameRoot(Group gameRoot) {
        this.gameRoot = gameRoot;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        WelcomeScene welcomeScene = new WelcomeScene();
        welcomeScene.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}