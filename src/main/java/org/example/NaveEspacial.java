package org.example;

public abstract class NaveEspacial implements Propulsable {
    protected String nombre;
    protected String destino;
    protected String combustible;
    protected double velocidadMaxima;
    protected boolean motoresEncendidos;

    public NaveEspacial(String nombre, String destino, String combustible, double velocidadMaxima) {
        this.nombre = nombre;
        this.destino = destino;
        this.combustible = combustible;
        this.velocidadMaxima = velocidadMaxima;
        this.motoresEncendidos = false;
    }

    public abstract void despegar();
    public abstract void ejecutarMision();

    public void mostrarInformacion() {
        System.out.println("\n----- INFORMACIÓN DE LA NAVE -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Destino: " + destino);
        System.out.println("Combustible: " + combustible);
        System.out.println("Velocidad máxima: " + velocidadMaxima + " km/h");
    }

    public void aterrizar() {
        System.out.println(nombre + " ha finalizado su operación.");
    }

    public void comunicar() {
        System.out.println(nombre + " enviando comunicación estándar a la base.");
    }

    public void comunicar(String mensaje) {
        System.out.println(nombre + " reporta: " + mensaje);
    }

    @Override
    public void encenderMotores() {
        motoresEncendidos = true;
        System.out.println(nombre + " ha encendido sus motores.");
    }

    @Override
    public void apagarMotores() {
        motoresEncendidos = false;
        System.out.println(nombre + " ha apagado sus motores.");
    }
}