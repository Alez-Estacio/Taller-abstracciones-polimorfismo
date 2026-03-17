package org.example;

public class EstacionEspacial extends NaveEspacial implements Habitable, Acoplable {
    private int capacidad;

    public EstacionEspacial(String nombre, String destino, String combustible, double velocidadMaxima, int capacidad) {
        super(nombre, destino, combustible, velocidadMaxima);
        this.capacidad = capacidad;
    }

    @Override
    public void despegar() {
        System.out.println(nombre + " fue ensamblada y puesta en órbita para operar permanentemente.");
    }

    @Override
    public void ejecutarMision() {
        System.out.println(nombre + " funciona como laboratorio orbital con capacidad para " + capacidad + " personas.");
    }

    @Override
    public void activarSoporteVital() {
        System.out.println(nombre + " mantiene condiciones seguras para la tripulación.");
    }

    @Override
    public void acoplar() {
        System.out.println(nombre + " recibe naves visitantes mediante puerto de acoplamiento.");
    }
}