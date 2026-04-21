package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciación Segura
        CamionDeReparto camion = new CamionDeReparto("CAM-001", 80.0, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQ-002", 100.0, 50000, 50);

        // 2. Prueba de Fuego (Validación)
        System.out.println("--- Validación de Setter ---");
        camion.setCombustible(-20.0);
        System.out.println("Combustible tras set(-20): " + camion.getCombustible()); // Debe ser 0

        // 3. Demostración de Polimorfismo
        System.out.println("\n--- Demostración de Polimorfismo ---");
        ArrayList<Transporte> flota = new ArrayList<>();
        
        // Reset de combustible para la prueba de viaje
        camion.setCombustible(50.0);
        buque.setCombustible(50.0);
        
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
            System.out.println("Transporte " + t.getIdTransporte() + 
                               " - Combustible final tras 100km: " + t.getCombustible());
        }
        
        System.out.println("\nNota: El camión gastó 20 unidades (refrigerado) y el buque 10 unidades.");
    }
}