package com.example;

public class BuqueCarga extends Transporte {
    private final int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El transporte " + getIdTransporte() + " está listo para descarga.");
    }

    public void mostrarDatos() {
        System.out.println("ID: " + getIdTransporte() + 
                           " | Combustible: " + getCombustible() + 
                           " | Contenedores: " + cantidadContenedores);
    }
}