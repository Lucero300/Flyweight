
package com.mycompany.flyweight;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    private static final String[] MARCAS  = {"Toyota", "Ford", "Chevrolet", "BMW", "Honda",
                                              "Nissan", "Mazda", "Hyundai", "Kia", "Mercedes"};
    private static final String[] COLORES = {"Rojo", "Azul", "Negro", "Blanco", "Gris",
                                              "Verde", "Amarillo", "Naranja"};
    private static final String[] MODELOS = {"Sedán", "SUV", "Hatchback", "Pickup", "Coupé",
                                              "Minivan", "Crossover"};

    public static void main(String[] args) {

        VehicleFlyweightFactory factory = new VehicleFlyweightFactory();
        Random rnd = new Random(42);

        final int TOTAL_VEHICLES = 4_000_000;

        System.out.println("=== Patrón Flyweight - Sistema de Gestión de Vehículos ===");
        System.out.printf("Creando %,d vehículos...%n%n", TOTAL_VEHICLES);
        
        System.out.println("--- Muestra de los primeros 5 vehículos ---");
        List<VehicleContext> muestra = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            VehicleContext v = crearVehiculoAleatorio(factory, rnd, i);
            muestra.add(v);
            v.display();
        }

        System.out.printf("%nCreando %,d vehículos adicionales (sin impresión)...%n",
                          TOTAL_VEHICLES - 5);

        long inicio = System.currentTimeMillis();
        for (int i = 5; i < TOTAL_VEHICLES; i++) {
            crearVehiculoAleatorio(factory, rnd, i);
        }
        long fin = System.currentTimeMillis();

        System.out.printf("Tiempo de creación: %d ms%n%n", (fin - inicio));

        System.out.println("--- Estadísticas del patrón Flyweight ---");
        System.out.printf("Total de vehículos creados : %,d%n", TOTAL_VEHICLES);
        System.out.printf("Objetos Flyweight en pool  : %d (combinaciones únicas de marca+color+modelo)%n",
                          factory.getTotalFlyweights());
        System.out.printf("Ahorro de objetos          : %,d objetos NO creados gracias al patrón%n%n",
                          TOTAL_VEHICLES - factory.getTotalFlyweights());

        factory.listFlyweights();

        System.out.println("\n--- Actualización de estado extrínseco (no afecta flyweight) ---");
        VehicleContext v = muestra.get(0);
        System.out.print("Antes: "); v.display();
        v.setPosicion(100.5f, 200.3f);
        v.setVelocidad(120.0f);
        System.out.print("Despues: "); v.display();

        System.out.println("\n--- Verificación de compartición de flyweights ---");
        VehicleFlyweight fw1 = factory.getFlyweight("Toyota", "Rojo", "Sedán");
        VehicleFlyweight fw2 = factory.getFlyweight("Toyota", "Rojo", "Sedán");
        System.out.println("¿fw1 == fw2 (misma instancia)? " + (fw1 == fw2));  

        VehicleFlyweight fw3 = factory.getFlyweight("Ford", "Azul", "SUV");
        System.out.println("¿fw1 == fw3 (distinta instancia)? " + (fw1 == fw3)); 

        System.out.println("\n=== Fin de la demostración ===");
    }

    private static VehicleContext crearVehiculoAleatorio(VehicleFlyweightFactory factory,
                                                          Random rnd, int index) {
        String marca   = MARCAS [rnd.nextInt(MARCAS.length)];
        String color   = COLORES[rnd.nextInt(COLORES.length)];
        String modelo  = MODELOS[rnd.nextInt(MODELOS.length)];
        String mat     = String.format("VH-%07d", index);
        float  x       = rnd.nextFloat() * 1000;
        float  y       = rnd.nextFloat() * 1000;
        float  vel     = rnd.nextFloat() * 200;

        return factory.createVehicle(mat, x, y, vel, marca, color, modelo);
    }}
