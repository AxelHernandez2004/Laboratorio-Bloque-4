package com.parque.dinos;

import com.parque.dinos.config.ConexionDB;
import com.parque.dinos.service.ParqueService;
import com.parque.dinos.simulation.SimulationEngine;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("=== INICIANDO SISTEMA DE CONTROL DE DINOSAURIOS ===");
         System.out.println("==================================================");

            ConexionDB.inicializarBaseDatos();

                ParqueService parqueService = new ParqueService();
                SimulationEngine motor = new SimulationEngine(parqueService);

        System.out.println("\n[Sistema] Parque inicializado de forma correcta.");
            System.out.println("[Sistema] Configuración externa inyectada con éxito.");
        System.out.println("[Sistema] Arrancando ciclo automático de simulación...");

                        for (int i = 0; i < 5; i++) {
                            motor.ejecutarPaso();
                            
                            try {
                                Thread.sleep(1500); 
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                            }
                        }

                        System.out.println("==================================================");
                        System.out.println("===   SIMULACIÓN FINALIZADA CORRECTAMENTE      ===");
                        System.out.println("==================================================");
                    }
}