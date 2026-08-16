package com.game2048.model;

import com.game2048.view.GameScene;
import com.game2048.view.TextMaker;
import javafx.animation.ScaleTransition;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

/**
 * Represents an individual cell on the board, managing its
 * graphical representation, numerical value, animations, and color changes.
 */

public class Cell {
    private final Rectangle rectangle;
    private final Group root;
    private Text textClass;
    private boolean modify = false;

    public Cell(double x, double y, double scale, Group root) {
        this.root = root;
        this.rectangle = new Rectangle(x, y, scale, scale);
        this.rectangle.setArcWidth(12.0);
        this.rectangle.setArcHeight(12.0);
        this.rectangle.setFill(getTileColor(0));

        this.textClass = TextMaker.getSingleInstance().madeText("0", x, y, root);
        root.getChildren().add(rectangle);
    }

    public boolean getModify() {
        return modify;
    }

    public void setModify(boolean modify) {
        this.modify = modify;
    }

    public int getNumber() {
        if (textClass == null) return 0;
        try {
            return Integer.parseInt(textClass.getText().trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setTextClass(Text text) {
        if (this.textClass != null) {
            root.getChildren().remove(this.textClass);
        }
        this.textClass = text;

        if (text != null && !"0".equals(text.getText())) {
            if (!root.getChildren().contains(text)) {
                root.getChildren().add(text);
            }
            setColorByNumber(getNumber());
            TextMaker.updateTextFormatting(this.textClass, this.textClass.getText(), getX(), getY(), getScale());
            playSpawnAnimation();
        } else {
            setColorByNumber(0);
        }
    }

    public void changeCell(Cell targetCell) {
        TextMaker.changeTwoText(this.textClass, targetCell.getTextClass());

        TextMaker.updateTextFormatting(this.textClass, this.textClass.getText(), this.getX(), this.getY(), this.getScale());
        TextMaker.updateTextFormatting(targetCell.getTextClass(), targetCell.getTextClass().getText(), targetCell.getX(), targetCell.getY(), targetCell.getScale());

        root.getChildren().remove(targetCell.getTextClass());
        root.getChildren().remove(this.textClass);

        if (!targetCell.getTextClass().getText().equals("0")) {
            root.getChildren().add(targetCell.getTextClass());
        }
        if (!this.textClass.getText().equals("0")) {
            root.getChildren().add(this.textClass);
        }

        this.setColorByNumber(this.getNumber());
        targetCell.setColorByNumber(targetCell.getNumber());
    }

    public void adder(Cell targetCell) {
        int sum = targetCell.getNumber() + this.getNumber();

        // Update destination tile
        targetCell.getTextClass().setText(String.valueOf(sum));
        TextMaker.updateTextFormatting(targetCell.getTextClass(), String.valueOf(sum), targetCell.getX(), targetCell.getY(), targetCell.getScale());
        targetCell.setColorByNumber(sum);
        targetCell.playMergeAnimation();

        // Clear source tile
        this.textClass.setText("0");
        root.getChildren().remove(this.textClass);
        this.setColorByNumber(0);
    }

    public void playSpawnAnimation() {
        ScaleTransition stRect = new ScaleTransition(Duration.millis(120), rectangle);
        stRect.setFromX(0.2);
        stRect.setFromY(0.2);
        stRect.setToX(1.0);
        stRect.setToY(1.0);

        ScaleTransition stText = new ScaleTransition(Duration.millis(120), textClass);
        stText.setFromX(0.2);
        stText.setFromY(0.2);
        stText.setToX(1.0);
        stText.setToY(1.0);

        stRect.play();
        stText.play();
    }

    public void playMergeAnimation() {
        ScaleTransition stRect = new ScaleTransition(Duration.millis(100), rectangle);
        stRect.setFromX(1.0);
        stRect.setFromY(1.0);
        stRect.setToX(1.15);
        stRect.setToY(1.15);
        stRect.setAutoReverse(true);
        stRect.setCycleCount(2);

        ScaleTransition stText = new ScaleTransition(Duration.millis(100), textClass);
        stText.setFromX(1.0);
        stText.setFromY(1.0);
        stText.setToX(1.15);
        stText.setToY(1.15);
        stText.setAutoReverse(true);
        stText.setCycleCount(2);

        stRect.play();
        stText.play();
    }

    public void setColorByNumber(int number) {
        rectangle.setFill(getTileColor(number));
    }

    public static Color getTileColor(int number) {
        return switch (number) {
            case 0 -> Color.rgb(205, 193, 180);
            case 2 -> Color.rgb(255, 235, 204);
            case 4 -> Color.rgb(237, 224, 200);
            case 8 -> Color.rgb(242, 177, 121);
            case 16 -> Color.rgb(245, 149, 99);
            case 32 -> Color.rgb(246, 124, 95);
            case 64 -> Color.rgb(246, 94, 59);
            case 128 -> Color.rgb(237, 207, 114);
            case 256 -> Color.rgb(237, 204, 97);
            case 512 -> Color.rgb(237, 200, 80);
            case 1024 -> Color.rgb(237, 197, 63);
            case 2048 -> Color.rgb(237, 194, 46);
            default -> Color.rgb(60, 58, 50);
        };
    }

    public double getX() {
        return rectangle.getX();
    }

    public double getY() {
        return rectangle.getY();
    }

    public double getScale() {
        return rectangle.getWidth();
    }

    public Text getTextClass() {
        return textClass;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }
}