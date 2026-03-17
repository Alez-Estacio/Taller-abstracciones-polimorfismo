package org.example;

public class SondaRobotica extends NaveEspacial implements Explorable {

    public SondaRobotica(String nombre, String destino, String combustible, double velocidadMaxima) {
        super(nombre, destino, combustible, velocidadMaxima);
    }

    @Override
    public void despegar() {
        System.out.println(nombre + " inicia su trayectoria automática sin tripulación.");
    }

    @Override
    public void ejecutarMision() {
        System.out.println(nombre + " está estudiando el cuerpo celeste de destino.");
    }

    @Override
    public void recolectarDatos() {
        System.out.println(nombre + " está recolectando muestras e información científica.");
    }
}