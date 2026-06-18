package com.br.robot.serial;

import com.br.robot.model.RobotState;
import com.fazecast.jSerialComm.SerialPort;

public class SerialConnection {

    private SerialPort port;

    public boolean connect(String portName) {

        port = SerialPort.getCommPort(portName);

        port.setBaudRate(9600);

        return port.openPort();
    }

    public void send(String command) {

        if(port != null && port.isOpen()) {

            byte[] data = command.getBytes();

            port.writeBytes(data, data.length);
        }
    }

    public void disconnect() {

        if(port != null) {

            port.closePort();
        }
    }
    public void sendState(RobotState state){
        String command =
                "BASE:" + (int) state.getBase()
                        + ";OMBRO:" + (int) state.getShoulder()
                        + ";COTOVELO:" + (int) state.getElbow()
                        + ";GARRA:" + (int) state.getGripper()
                        + "\n";
        send(command);
    }
}