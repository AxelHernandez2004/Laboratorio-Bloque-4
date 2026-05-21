package com.parque.dinos.model;

public abstract class Dinosaurio {
    private String id;
    private String nombre;
    private String especie;
    private int salud; 
    private int hambre; 
    private boolean escapado;

    public Dinosaurio(String id, String nombre, String especie) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.salud = 100;
        this.hambre = 20; 
        this.escapado = false;
    }

            public abstract void alimentar();

            public void pasarTiempo() {
                this.hambre += 10;
                if (this.hambre > 80) {
                    this.salud -= 15; 
                }
                if (this.salud < 0) this.salud = 0;
                if (this.hambre > 100) this.hambre = 100;
            }

                // Getters y Setters
                public String getId() { return id; }
                public String getNombre() { return nombre; }
                public String getEspecie() { return especie; }
                public int getSalud() { return salud; }
                public void setSalud(int salud) { this.salud = salud; }
                public int getHambre() { return hambre; }
                public void setHambre(int hambre) { this.hambre = hambre; }
                public boolean isEscapado() { return escapado; }
                public void setEscapado(boolean escapado) { this.escapado = escapado; }
        }