package com.br.robot.view;

import com.br.robot.model.RobotState;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class RobotCanvas extends Canvas {

    public RobotCanvas(double width, double height) {

        super(width, height);

    }

    public void draw(RobotState state) {

        GraphicsContext gc = getGraphicsContext2D();

        gc.setStroke(Color.web("#5f6775"));
        gc.setLineWidth(6);

        gc.clearRect(0, 0, getWidth(), getHeight());

        double x1 = 250;
        double y1 = 450;

        double comprimento1 = 180;
        double comprimento2 = 150;
        double comprimento3 = 60;

        double shoulderAngle =
                Math.toRadians(state.getShoulder());

        double elbowAngle =
                shoulderAngle +
                        Math.toRadians(state.getElbow());

        double x2 =
                x1 + comprimento1 * Math.cos(shoulderAngle);

        double y2 =
                y1 - comprimento1 * Math.sin(shoulderAngle);

        double x3 =
                x2 + comprimento2 * Math.cos(elbowAngle);

        double y3 =
                y2 - comprimento2 * Math.sin(elbowAngle);

        double x4 =
                x3 + comprimento3 * Math.cos(elbowAngle);

        double y4 =
                y3 - comprimento3 * Math.sin(elbowAngle);

        gc.strokeLine(x1, y1, x2, y2);
        gc.strokeLine(x2, y2, x3, y3);
        gc.strokeLine(x3, y3, x4, y4);

        gc.fillOval(x1 - 20, y1 - 20, 40, 40);
        gc.fillOval(x2 - 20, y2 - 20, 40, 40);
        gc.fillOval(x3 - 20, y3 - 20, 40, 40);
    }
}