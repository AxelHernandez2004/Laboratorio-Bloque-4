package com.parque.dinos.model;

import java.util.ArrayList;
import java.util.List;

public class Zona {
    private String nombre;
    private int capacidadMaxima;
    private List<Turista> turistasPresentes;

            public Zona(String nombre, int capacidadMaxima) {
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.turistasPresentes = new ArrayList<>();
    }

        public boolean agregarTurista(Turista turista) {
        if (turistasPresentes.size() < capacidadMaxima) {
            turistasPresentes.add(turista);
                turista.setZonaActual(this.nombre);

            return true;
        }


        return false; // Zona llena
    }

    public void removerTurista(Turista turista) {
        turistasPresentes.remove(turista);
    }
    

            // Getters
            public String getNombre() { return nombre; }
            public int getCapacidadMaxima() { return capacidadMaxima; }
            public List<Turista> getTuristasPresentes() { return turistasPresentes; }
            public int getOcupacionActual() { return turistasPresentes.size(); }
}