package com.parque.dinos.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ModelosTest {

    @Test
    public void testCobrarPresupuestoSuficiente() {
        Turista turista = new Turista("T-TEST", "Axel", 300.0);
        boolean exito = turista.cobrar(100.0);
        
        assertTrue(exito);
        assertEquals(200.0, turista.getPresupuesto());
    }

                
                @Test
                public void testCobrarPresupuestoInsuficiente() {
                    Turista turista = new Turista("T-TEST", "Axel", 50.0);
                    boolean exito = turista.cobrar(100.0);
                    
                    assertFalse(exito);
                    assertEquals(50.0, turista.getPresupuesto());
                }

        @Test
        public void testModificarSatisfaccionLimites() {
            Turista turista = new Turista("T-TEST", "Axel", 100.0);
            
            turista.modificarSatisfaccion(50);
            assertEquals(100, turista.getSatisfaccion());
            
            turista.modificarSatisfaccion(-120);
            assertEquals(0, turista.getSatisfaccion());
        }

                    @Test
                    public void testCapacidadMaximaZona() {
                        Zona zona = new Zona("Zona Test", 2);
                        Turista t1 = new Turista("1", "T1", 100.0);
                        Turista t2 = new Turista("2", "T2", 100.0);
                        Turista t3 = new Turista("3", "T3", 100.0);

                        assertTrue(zona.agregarTurista(t1));
                        assertTrue(zona.agregarTurista(t2));
                        assertFalse(zona.agregarTurista(t3));
                    }
}