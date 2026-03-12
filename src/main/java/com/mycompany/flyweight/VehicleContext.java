
package com.mycompany.flyweight;
public class VehicleContext {

    private final String matricula;
    private float posX;
    private float posY;
    private float velocidadActual;

    private final VehicleFlyweight flyweight;

    public VehicleContext(String matricula, float posX, float posY,
                          float velocidadActual, VehicleFlyweight flyweight) {
        this.matricula       = matricula;
        this.posX            = posX;
        this.posY            = posY;
        this.velocidadActual = velocidadActual;
        this.flyweight       = flyweight;
    }

    public void display() {
        flyweight.display(matricula, posX, posY, velocidadActual);
    }

    public String getMatricula()     { return matricula; }
    public float  getPosX()          { return posX; }
    public float  getPosY()          { return posY; }
    public float  getVelocidad()     { return velocidadActual; }

    public void setPosicion(float x, float y) {
        this.posX = x;
        this.posY = y;
    }

    public void setVelocidad(float v) { this.velocidadActual = v; }
}
