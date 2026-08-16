package com.game2048.view;

import com.game2048.model.Cell;
import javafx.animation.Animation;
import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *View class responsible for rendering the welcome landing page,
 *Displaying the title, animated mini preview grid, and navigation buttons.
 */
public class WelcomeScene {

    /**
     *Constructs and displays the welcome scene on the primary application stage.
     *
     * @param primaryStage The main JavaFX stage where the scene is displayed.
     */
    public void show(Stage primaryStage) {
        Group root = new Group();
        Scene scene = new Scene(root, 900, 900, Color.rgb(250, 248, 239));

        StackPane previewBoard = createMiniBoard();

        ScaleTransition pulse = new ScaleTransition(Duration.millis(1000), previewBoard);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.05);
        pulse.setToY(1.05);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();

        Text title = new Text("2048");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 64));
        title.setFill(Color.rgb(119, 110, 101));

        Button playBtn = new Button("Play");
        styleButton(playBtn, "#8f7a66", 140, 48);
        playBtn.setOnAction(e -> MainBridge.restartToGame(primaryStage));

        Button quitBtn = new Button("Quit");
        styleButton(quitBtn, "#e76f51", 140, 48);
        quitBtn.setOnAction(e -> primaryStage.close());

        HBox buttonRow = new HBox(20, playBtn, quitBtn);
        buttonRow.setAlignment(Pos.CENTER);

        VBox layout = new VBox(25, previewBoard, title, buttonRow);
        layout.setAlignment(Pos.CENTER);
        layout.setPrefSize(900, 900);

        root.getChildren().add(layout);
        primaryStage.setScene(scene);
        primaryStage.setTitle("2048");
        primaryStage.show();
    }

    private StackPane createMiniBoard() {
        Rectangle boardBg = new Rectangle(180, 180);
        boardBg.setFill(Color.rgb(187, 173, 160));
        boardBg.setArcWidth(16);
        boardBg.setArcHeight(16);

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);

        grid.add(createMiniTile(2), 0, 0);
        grid.add(createMiniTile(4), 1, 0);
        grid.add(createMiniTile(8), 0, 1);
        grid.add(createMiniTile(2048), 1, 1);

        StackPane boardPane = new StackPane(boardBg, grid);
        boardPane.setAlignment(Pos.CENTER);
        return boardPane;
    }

    private StackPane createMiniTile(int number) {
        Rectangle tile = new Rectangle(72, 72);
        tile.setFill(Cell.getTileColor(number));
        tile.setArcWidth(10);
        tile.setArcHeight(10);

        Text text = new Text(String.valueOf(number));
        text.setFont(Font.font("Arial", FontWeight.BOLD, number >= 1000 ? 20 : 26));
        text.setFill((number == 2 || number == 4) ? Color.rgb(119, 110, 101) : Color.rgb(249, 246, 242));

        return new StackPane(tile, text);
    }

    private void styleButton(Button btn, String bgColor, double width, double height) {
        btn.setPrefWidth(width);
        btn.setPrefHeight(height);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        btn.setTextFill(Color.WHITE);
        btn.setFocusTraversable(false);
        btn.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 10px; -fx-cursor: hand;");
    }
}