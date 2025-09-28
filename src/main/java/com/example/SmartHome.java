package com.example;

public class SmartHome {
    // КОМПОЗИЦИЯ: создаются внутри класса
    private SecuritySystem security;
    private ClimateControl climate;

    // АССОЦИАЦИЯ через интерфейс: массив объектов SmartLightInterface
    private SmartLightInterface[] lights;

    // АГРЕГАЦИЯ: передается извне
    private CentralHub hub;

    private String homeName;

    // Конструктор с АГРЕГАЦИЕЙ (hub передается извне)
    public SmartHome(String homeName, CentralHub hub) {
        this.homeName = homeName;
        this.hub = hub;

        // КОМПОЗИЦИЯ: создаем объекты внутри
        this.security = new SecuritySystem();
        this.climate = new ClimateControl();

        System.out.println("Умный дом '" + homeName + "' создан!");
    }

    // Метод для установки АССОЦИАЦИИ (лампы передаются извне)
    public void installLights(SmartLightInterface[] lightArray) {
        this.lights = lightArray;
        System.out.println("Установлено " + lightArray.length + " умных ламп");
    }

    // Метод с ЗАВИСИМОСТЬЮ (User передается только на время выполнения)
    public void userArrival(User user, String password) {
        System.out.println("\n--- Прибытие пользователя ---");
        user.say("Я дома!");

        if (user.authenticate(password)) {
            System.out.println("Пользователь " + user.getName() + " авторизован");
            security.disarmSystem(); // Отключаем охрану
            turnOnLights();          // Включаем свет
            climate.setTargetTemperature(23.5); // Устанавливаем комфортную температуру
            hub.sendCommand("all", "welcome_mode");
        } else {
            System.out.println("Ошибка авторизации!");
            security.triggerAlarm(); // Включаем сигнализацию
        }
        System.out.println("--- --- ---\n");
    }

    public void userDeparture(User user) {
        System.out.println("\n--- Уход пользователя ---");
        user.say("Я ухожу, охраняй дом!");
        security.armSystem();    // Включаем охрану
        turnOffLights();         // Выключаем свет
        climate.setTargetTemperature(18.0); // Экономный режим
        hub.sendCommand("all", "away_mode");
        System.out.println("--- --- ---\n");
    }

    public void simulateIntruder() {
        System.out.println("\nСимуляция проникновения!");
        security.triggerAlarm();
        hub.sendCommand("all", "alarm_mode");
        System.out.println();
    }

    public void reportStatus() {
        System.out.println("\nСТАТУС УМНОГО ДОМА '" + homeName + "'");
        System.out.println("Охрана: " + security.getStatus());
        System.out.println("Климат: " + climate.getStatus());
        System.out.println("Хаб: " + (hub.isConnected() ? "Подключен" : "Отключен"));
        if (lights != null) {
            System.out.println("Лампы:");
            for (SmartLightInterface light : lights) {
                System.out.println("  " + light.getStatus());
            }
        }
        System.out.println();
    }

    // Приватные вспомогательные методы
    private void turnOnLights() {
        if (lights != null) {
            for (SmartLightInterface light : lights) {
                light.turnOn();
            }
        }
    }

    private void turnOffLights() {
        if (lights != null) {
            for (SmartLightInterface light : lights) {
                light.turnOff();
            }
        }
    }
}
