package org.example.homework3;

import org.example.homework3.enums.EngineType;
import org.example.homework3.enums.FuelType;
import java.util.HashMap;
import java.util.Map;


public class Homework3 {


    private static final Map<String, Transport> transports = new HashMap<>();


    public static void main(String[] args) {
        // Создаем транспорт
        transports.put("car1", new Car("Toyota Camry", 2022,
                new Engine(EngineType.INTERNAL_COMBUSTION, 220, FuelType.PETROL), 4, "передний"));
        transports.put("bicycle1", new Bicycle("Аист", 2023, 21, "деревенский"));
        transports.put("airplane1", new Airplane("Добролет", 2020,
                new Engine(EngineType.JET_ENGINE, 900, FuelType.KEROSENE), 35.8, 12500));
        transports.put("scooter1", new ElectricScooter("Безумное моноколесо", 2023,
                new Engine(EngineType.ELECTRIC_MOTOR, 25, FuelType.ELECTRIC), 10.5, 30));


        for (Transport transport : transports.values()) {
            System.out.println(transport.getInfo());
            transport.start();
            transport.accelerate(50);
            transport.stop();
            System.out.println("----------------------");
        }
    }

    public interface Transport {
        void start();
        void stop();
        String getInfo();
        void accelerate(double speed);
        void brake();
    }
}