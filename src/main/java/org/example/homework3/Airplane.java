package org.example.homework3;

import org.example.homework3.enums.TransportType;

public final class Airplane extends Transport {
    private final double wingspan;
    private final double maxAltitude;
    private final TransportType type = TransportType.PLAIN;

    public Airplane(String model, int year, Engine engine, double wingspan, double maxAltitude) {
        super(model, year, engine);
        this.wingspan = wingspan;
        this.maxAltitude = maxAltitude;
    }

    @Override
    public void start() {
        System.out.printf("Самолет %s запустил двигатели\n", model);
    }

    @Override
    public void stop() {
        brake();
        System.out.printf("Самолет %s завершил полет\n", model);
    }

    @Override
    public String getInfo() {
        return String.format("%s %s (%d г.)\n" +
                        "   Двигатель: %s\n" +
                        "   Размах крыльев: %.1f м, Макс. высота: %.0f м",
                type.getDescription(), model, year, engine.getInfo(), wingspan, maxAltitude);
    }
}