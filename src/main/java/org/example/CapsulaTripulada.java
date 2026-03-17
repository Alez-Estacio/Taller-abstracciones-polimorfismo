package org.example;

public class CapsulaTripulada extends NaveEspacial implements Habitable, Acoplable {
    private int numeroAstronautas;

    public CapsulaTripulada(String nombre, String destino, String combustible, double velocidadMaxima, int numeroAstronautas) {
        super(nombre, destino, combustible, velocidadMaxima);
        this.numeroAstronautas = numeroAstronautas;
    }

    @Override
    public void despegar() {
        System.out.println(nombre + " despega con " + numeroAstronautas + " astronautas a bordo.");
    }

    @Override
    public void ejecutarMision() {
        System.out.println(nombre + " realiza una misión tripulada de investigación y mantenimiento.");
    }

    @Override
    public void activarSoporteVital() {
        System.out.println(nombre + " activa oxígeno, presión interna y control térmico.");
    }

    @Override
    public void acoplar() {
        System.out.println(nombre + " se ha acoplado correctamente a la estación espacial.");
    }
}