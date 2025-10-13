package org.example.homework3;

import org.example.homework3.enums.TransportType;

public final class Car extends Transport {
    private final int doors;
    private final String driveType;
    private final TransportType type = TransportType.CAR;

    public Car(String model, int year, Engine engine, int doors, String driveType) {
        super(model, year, engine);
        this.doors = doors;
        this.driveType = driveType;
    }

    @Override
    public void start() {
        System.out.printf("Автомобиль %s завелся\n", model);
    }

    @Override
    public void stop() {
        brake();
        System.out.printf("Автомобиль %s заглушен\n", model);
    }

    @Override
    public String getInfo() {
        return String.format("%s %s (%d г.)\n" +
                        "   Двигатель: %s\n" +
                        "   Двери: %d, Привод: %s",
                type.getDescription(), model, year, engine.getInfo(), doors, driveType);
    }
}