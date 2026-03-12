
package com.mycompany.flyweight;
import java.util.HashMap;
import java.util.Map;

public class VehicleFlyweightFactory {

    private final Map<String, VehicleFlyweight> flyweights = new HashMap<>();

    public VehicleFlyweight getFlyweight(String marca, String color, String modelo) {
        String key = buildKey(marca, color, modelo);
        flyweights.computeIfAbsent(key, k -> new VehicleFlyweightImpl(marca, color, modelo));
        return flyweights.get(key);
    }

    public VehicleContext createVehicle(String matricula, float x, float y,
                                        float velocidad,
                                        String marca, String color, String modelo) {
        VehicleFlyweight fw = getFlyweight(marca, color, modelo);
        return new VehicleContext(matricula, x, y, velocidad, fw);
    }

    public int getTotalFlyweights() { return flyweights.size(); }

    public void listFlyweights() {
        System.out.println("Flyweights en pool (" + flyweights.size() + "):");
        flyweights.forEach((k, v) -> System.out.println("  " + k));
    }

    private String buildKey(String marca, String color, String modelo) {
        return marca + "_" + color + "_" + modelo;
    }
}
