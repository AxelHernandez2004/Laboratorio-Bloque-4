package com.parque.dinos.model;

public class Turista {
    private String id;
    private String nombre;
    private double presupuesto;
    private int satisfaccion; 
    private String zonaActual; 

        public Turista(String id, String nombre, double presupuesto) {
        this.id = id;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.satisfaccion = 100; 
        this.zonaActual = "Lugar de arribo"; 
    }

            public boolean cobrar(double cantidad) {
                if (this.presupuesto >= cantidad) {
                    this.presupuesto -= cantidad;
                    return true;
                }
                return false;
            }

    public void modificarSatisfaccion(int cambio) {
        this.satisfaccion = Math.max(0, Math.min(100, this.satisfaccion + cambio));
    }

            public String getId() { return id; }
            public String getNombre() { return nombre; }
            public double getPresupuesto() { return presupuesto; }
            public int getSatisfaccion() { return satisfaccion; }
            public String getZonaActual() { return zonaActual; }
            public void setZonaActual(String zonaActual) { this.zonaActual = zonaActual; }
}