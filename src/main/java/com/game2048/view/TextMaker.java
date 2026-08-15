package com.game2048.view;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;

public class TextMaker {
    private static TextMaker singleInstance = null;

    private TextMaker() {}

    public static TextMaker getSingleInstance() {
        if (singleInstance == null) {
            singleInstance = new TextMaker();
        }
        return singleInstance;
    }

    public Text madeText(String input, double xCell, double yCell, Group root) {
        double length = GameScene.getLENGTH();
        Text text = new Text(input);
        text.setBoundsType(TextBoundsType.VISUAL);
        updateTextFormatting(text, input, xCell, yCell, length);
        return text;
    }

    public static void updateTextFormatting(Text text, String input, double xCell, double yCell, double cellSize) {
        text.setText(input);

        int digits = input.length();
        double fontSize = switch (digits) {
            case 1, 2 -> cellSize * 0.42;
            case 3 -> cellSize * 0.32;
            case 4 -> cellSize * 0.25;
            default -> cellSize * 0.20;
        };

        text.setFont(Font.font("Arial", FontWeight.BOLD, fontSize));

        if ("2".equals(input) || "4".equals(input)) {
            text.setFill(Color.rgb(119, 110, 101));
        } else {
            text.setFill(Color.rgb(249, 246, 242));
        }

        //center text
        double textWidth = text.getLayoutBounds().getWidth();
        double textHeight = text.getLayoutBounds().getHeight();
        text.relocate(xCell + (cellSize - textWidth) / 2.0, yCell + (cellSize - textHeight) / 2.0);
    }

    public static void changeTwoText(Text first, Text second) {
        String temp = first.getText();
        first.setText(second.getText());
        second.setText(temp);
    }
}