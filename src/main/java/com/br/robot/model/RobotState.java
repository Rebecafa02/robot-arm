package com.br.robot.model;

import lombok.Data;

@Data
public class RobotState {
    private double base = 90;
    private double shoulder = 90;
    private double elbow = 90;
    private double gripper = 0;

}
