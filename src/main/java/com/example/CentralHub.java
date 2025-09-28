package com.example;

public class CentralHub {
    private String hubId;
    private boolean isConnected;

    public CentralHub(String hubId) {
        this.hubId = hubId;
        this.isConnected = false;
        System.out.println("Центральный хаб '" + hubId + "' создан");
    }

    public void connect() {
        this.isConnected = true;
        System.out.println("Хаб '" + hubId + "' подключен к сети");
    }

    public void disconnect() {
        this.isConnected = false;
        System.out.println("Хаб '" + hubId + "' отключен от сети");
    }

    public void sendCommand(String device, String command) {
        if (isConnected) {
            System.out.println("Команда отправлена: " + device + " -> " + command);
        } else {
            System.out.println("Ошибка: хаб не подключен");
        }
    }

    public boolean isConnected() {
        return isConnected;
    }

    public String getHubId() {
        return hubId;
    }
}
