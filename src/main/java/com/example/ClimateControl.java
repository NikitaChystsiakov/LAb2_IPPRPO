package com.example;

public class ClimateControl {
    private double currentTemperature;
    private double targetTemperature;
    private boolean isHeating;
    private boolean isCooling;

    public ClimateControl() {
        this.currentTemperature = 22.0;
        this.targetTemperature = 22.0;
        this.isHeating = false;
        this.isCooling = false;
        System.out.println("Система климат-контроля инициализирована");
    }

    public void setTargetTemperature(double temperature) {
        this.targetTemperature = temperature;
        adjustClimate();
        System.out.println("Целевая температура установлена: " + temperature + "°C");
    }

    private void adjustClimate() {
        isHeating = currentTemperature < targetTemperature;
        isCooling = currentTemperature > targetTemperature;

        if (isHeating) {
            System.out.println("Включен обогрев");
        } else if (isCooling) {
            System.out.println("❄Включено охлаждение");
        } else {
            System.out.println("Температура в норме");
        }
    }

    public void updateTemperature(double newTemp) {
        this.currentTemperature = newTemp;
        adjustClimate();
    }

    public String getStatus() {
        return "Текущая: " + currentTemperature + "°C, Целевая: " + targetTemperature + "°C";
    }
}
