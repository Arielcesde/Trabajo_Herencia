package com.example;

public class CamionDeReparto extends Transporte {
    private final boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {
        if (tieneRefrigeracion) {
            // Consumo doble: 2 unidades por cada 10km
            double consumo = ((double) distancia / 10) * 2;
            setCombustible(getCombustible() - consumo);
        } else {
            super.viajar(distancia);
        }
    }
}