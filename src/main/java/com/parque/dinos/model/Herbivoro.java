package com.parque.dinos.model;

public class Herbivoro extends Dinosaurio {
    private String tipoPlantaFavorita;

    public Herbivoro(String id, String nombre, String especie, String tipoPlantaFavorita) {
        super(id, nombre, especie);
            this.tipoPlantaFavorita = tipoPlantaFavorita;
    }


    @Override
            public void alimentar() {
        setHambre(Math.max(0, getHambre() - 30));
        setSalud(Math.min(100, getSalud() + 10));
    }

public String getTipoPlantaFavorita() { return tipoPlantaFavorita; }
}