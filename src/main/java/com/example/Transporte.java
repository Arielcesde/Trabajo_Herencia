package com.example;

public class Transporte {
    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = Math.max(0, Math.min(100, combustible));
        this.capacidadCarga = capacidadCarga;
    }

    // Setters con lógica requerida

    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }

    public final void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: La capacidad de carga no puede ser negativa.");
        } else {
            this.capacidadCarga = carga;
        }
    }

    // Getters necesarios para Main y subclases
    public String getIdTransporte() { return idTransporte; }
    public double getCombustible() { return combustible; }
    public double getCapacidadCarga() { return capacidadCarga; }

    public void viajar(int distancia) {
        double consumo = (double) distancia / 10;
        this.combustible -= consumo;
    }

}