package org.example;

public class Lanzadera extends NaveEspacial {
    private double cargaUtil;

    public Lanzadera(String nombre, String destino, String combustible, double velocidadMaxima, double cargaUtil) {
        super(nombre, destino, combustible, velocidadMaxima);
        this.cargaUtil = cargaUtil;
    }

    @Override
    public void despegar() {
        System.out.println(nombre + " despega con gran potencia para colocar carga en órbita.");
    }

    @Override
    public void ejecutarMision() {
        System.out.println(nombre + " está transportando " + cargaUtil + " toneladas de carga útil.");
    }
}