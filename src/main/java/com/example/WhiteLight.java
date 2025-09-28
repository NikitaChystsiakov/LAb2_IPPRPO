package com.example;

public class WhiteLight implements SmartLightInterface {
    private String location;
    private boolean isOn;

    public WhiteLight(String location) {
        this.location = location;
        this.isOn = false;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("Белая лампа в " + location + " включена");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("Белая лампа в " + location + " выключена");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public String getStatus() { return "Белая лампа в " + location + " " + (isOn ? "включена" : "выключена"); }


}

