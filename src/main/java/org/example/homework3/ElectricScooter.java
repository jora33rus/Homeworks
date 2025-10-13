package org.example.homework3;

import org.example.homework3.enums.TransportType;

public final class ElectricScooter extends Transport {
    private final double batteryCapacity;
    private final int maxRange;
    private final TransportType type = TransportType.ELECTROSCUTER;

    public ElectricScooter(String model, int year, Engine engine, double batteryCapacity, int maxRange) {
        super(model, year, engine);
        this.batteryCapacity = batteryCapacity;
        this.maxRange = maxRange;
    }

    @Override
    public void start() {
        System.out.printf("Электросамокат %s включен\n", model);
    }

    @Override
    public void stop() {
        brake();
        System.out.printf("Электросамокат %s выключен\n", model);
    }

    @Override
    public String getInfo() {
        return String.format("%s %s (%d г.)\n" +
                        "   Двигатель: %s\n" +
                        "   Батарея: %.1f А·ч, Запас хода: %d км",
                type.getDescription(), model, year, engine.getInfo(), batteryCapacity, maxRange);
    }


}