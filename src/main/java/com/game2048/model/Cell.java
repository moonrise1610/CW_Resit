package com.game2048.model;

import com.game2048.view.GameScene;
import com.game2048.view.TextMaker;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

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

        targetCell.getTextClass().setText(String.valueOf(sum));
        TextMaker.updateTextFormatting(targetCell.getTextClass(), String.valueOf(sum), targetCell.getX(), targetCell.getY(), targetCell.getScale());
        targetCell.setColorByNumber(sum);

        //clear cell
        this.textClass.setText("0");
        root.getChildren().remove(this.textClass);
        this.setColorByNumber(0);
    }

    public void setColorByNumber(int number) {
        rectangle.setFill(getTileColor(number));
    }

    public static Color getTileColor(int number) {
        return switch (number) {
            case 0 -> Color.rgb(205, 193, 180, 0.4);
            case 2 -> Color.rgb(238, 228, 218);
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