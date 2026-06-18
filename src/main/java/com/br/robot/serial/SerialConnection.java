package com.br.robot.serial;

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
}