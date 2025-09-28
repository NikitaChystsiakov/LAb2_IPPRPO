package com.example;

public class ColorLight implements SmartLightInterface {
    private String location;
    private boolean isOn;
    private String color;

    public ColorLight(String location, String color) {
        this.location = location;
        this.color = color;
        this.isOn = false;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("Цветная лампа в " + location + " включена, цвет: " + color);
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("Цветная лампа в " + location + " выключена");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public String getStatus() { return "Цветная лампа в " + location + " " + (isOn ? "включена, цвет: " + color : "выключена"); }
}

