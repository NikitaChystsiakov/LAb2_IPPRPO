package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК СИСТЕМЫ УМНЫЙ ДОМ ===\n");

        // 1. Создаем компоненты (части системы)
        CentralHub mainHub = new CentralHub("MainHub-1"); // АГРЕГАЦИЯ
        mainHub.connect();

        // 2. Создаем лампы через интерфейс (слабая связь)
        SmartLightInterface livingRoomLight = new WhiteLight("Гостиная");
        SmartLightInterface kitchenLight = new ColorLight("Кухня", "синий");
        SmartLightInterface bedroomLight = new WhiteLight("Спальня");
        SmartLightInterface[] allLights = {livingRoomLight, kitchenLight, bedroomLight}; // АССОЦИАЦИЯ

        // 3. Создаем пользователя (ЗАВИСИМОСТЬ)
        User adminUser = new User("Антон", "qwerty123");

        // 4. Собираем умный дом (КОМПОЗИЦИЯ + АГРЕГАЦИЯ)
        SmartHome mySmartHome = new SmartHome("Уютный дом", mainHub); // Агрегация (hub)
        mySmartHome.installLights(allLights); // Ассоциация (лампы через интерфейс)

        // 5. Демонстрируем работу системы
        mySmartHome.reportStatus();

        // Пользователь приходит домой (Зависимость)
        mySmartHome.userArrival(adminUser, "qwerty123");
        mySmartHome.reportStatus();

        // Пользователь уходит (Зависимость)
        mySmartHome.userDeparture(adminUser);
        mySmartHome.reportStatus();

        // Симуляция проникновения
        mySmartHome.simulateIntruder();
        mySmartHome.reportStatus();

        System.out.println("=== РАБОТА СИСТЕМЫ ЗАВЕРШЕНА ===");
    }
}
