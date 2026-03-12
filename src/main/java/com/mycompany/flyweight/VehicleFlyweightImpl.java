
package com.mycompany.flyweight;
public class VehicleFlyweightImpl implements VehicleFlyweight {

    private final String marca;
    private final String color;
    private final String modelo;

    public VehicleFlyweightImpl(String marca, String color, String modelo) {
        this.marca  = marca;
        this.color  = color;
        this.modelo = modelo;
    }

    @Override
    public void display(String matricula, float x, float y, float velocidad) {
        System.out.printf(
            "[%s %s %s] | Matrícula: %-10s | Pos: (%.1f, %.1f) | Velocidad: %.1f km/h%n",
            marca, modelo, color, matricula, x, y, velocidad
        );
    }

    @Override
    public String getMarca() { return marca; }

    public String getColor()  { return color; }
    public String getModelo() { return modelo; }

    @Override
    public String toString() {
        return String.format("Flyweight[%s-%s-%s]", marca, modelo, color);
    }
}
