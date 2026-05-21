package com.parque.dinos.model;

public class Carnivoro extends Dinosaurio {
    private int nivelAgresividad; 

    public Carnivoro(String id, String nombre, String especie, int nivelAgresividad) {
        super(id, nombre, especie);
        this.nivelAgresividad = nivelAgresividad;
    }

        @Override
            public void alimentar() {

                setHambre(Math.max(0, getHambre() - 50));
                setSalud(Math.min(100, getSalud() + 5));
            }

            public int getNivelAgresividad() { return nivelAgresividad; }
}