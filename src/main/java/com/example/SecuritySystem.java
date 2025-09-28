package com.example;

public class SecuritySystem {
    private boolean isArmed;
    private boolean alarmTriggered;

    public SecuritySystem() {
        this.isArmed = false;
        this.alarmTriggered = false;
        System.out.println("Система безопасности инициализирована");
    }

    public void armSystem() {
        this.isArmed = true;
        System.out.println("Система безопасности активирована");
    }

    public void disarmSystem() {
        this.isArmed = false;
        this.alarmTriggered = false;
        System.out.println("Система безопасности деактивирована");
    }

    public void triggerAlarm() {
        if (isArmed) {
            this.alarmTriggered = true;
            System.out.println("СИГНАЛИЗАЦИЯ! Обнаружено проникновение!");
        }
    }

    public boolean isArmed() {
        return isArmed;
    }

    public String getStatus() {
        return isArmed ? (alarmTriggered ? "Тревога!" : "Охрана активна") : "Выключена";
    }
}