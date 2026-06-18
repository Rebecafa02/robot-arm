package com.br.robot.controller;

import com.br.robot.model.RobotState;
import com.br.robot.view.RobotCanvas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;

public class MainController {

    @FXML
    private Slider baseSlider;

    @FXML
    private Slider shoulderSlider;

    @FXML
    private Slider elbowSlider;

    @FXML
    private Slider gripperSlider;

    @FXML
    private ProgressBar progressBar;

    @FXML
    private Label statusLabel;

    @FXML
    private ListView<String> routineList;
    @FXML
    private Pane robotArea;

    private RobotCanvas robotCanvas;

    private RobotState robotState = new RobotState();

    @FXML
    public void initialize() {

        robotCanvas = new RobotCanvas(900, 600);

        robotArea.getChildren().add(robotCanvas);

        robotCanvas.draw(robotState);

    }

    private void configureSliders() {

    }

    @FXML
    private void executeRoutine() {

        statusLabel.setText("Status: Executando");

        progressBar.setProgress(0.0);

        String routine = routineList.getSelectionModel().getSelectedItem();

        System.out.println("Executando: " + routine);
    }
}
