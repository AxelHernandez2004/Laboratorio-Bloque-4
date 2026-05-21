package com.parque.dinos.service;

import com.parque.dinos.config.ConfigService;
import com.parque.dinos.model.*;
import com.parque.dinos.repository.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;


public class ParqueService {
    private Map<String, Zona> zonas;
    private List<Dinosaurio> dinosaurios;
    private List<Turista> turistas;
    
    private IngresoRepository ingresoRepo;
    private GastoRepository gastoRepo;
    
    private ConfigService config;
    private Random random;

    public ParqueService() {
        this.zonas = new HashMap<>();
        this.dinosaurios = new ArrayList<>();
        this.turistas = new ArrayList<>();
        this.ingresoRepo = new IngresoRepository();
        this.gastoRepo = new GastoRepository();
        this.config = ConfigService.getInstancia();
        this.random = new Random();
        
            inicializarParque();
    }



    // Configurar los requerimientos
    private void inicializarParque() {
        // 1-Crear las zonas
        zonas.put("Lugar de arribo", new Zona("Lugar de arribo", 100));
        zonas.put("Recinto Central", new Zona("Recinto Central", 80));
        zonas.put("Baños y Spa", new Zona("Baños y Spa", 20));
        zonas.put("Planta de Energía", new Zona("Planta de Energía", 10));
        zonas.put("Recinto de Observación Carnívoros", new Zona("Recinto de Observación Carnívoros", 40));
        zonas.put("Recinto de Observación Herbívoros", new Zona("Recinto de Observación Herbívoros", 50));

        // 2-Cargar Turistas 
        int cantTuristas = config.getPropiedadInt("parque.turistas.inicial", 30);
        double precioBoleto = config.getPropiedadDouble("precio.boleto", 150.0);
        
        for (int i = 1; i <= cantTuristas; i++) {
            //3- Cada turista entra con presupuesto aleatorio entre $200 y $500
            double presupuesto = 200 + random.nextInt(301);
            Turista t = new Turista("T-" + i, "Turista " + i, presupuesto);
            
     // 4- Cobrar boleto de entrada e ingresarlo a la BD
            if (t.cobrar(precioBoleto)) {
                ingresoRepo.guardarIngreso("Venta de Boleto Entrada - " + t.getId(), precioBoleto, 0);
            }

    //5- Inicio en punto de entrada obligatorio
            zonas.get("Lugar de arribo").agregarTurista(t);
            turistas.add(t);
        }



        // 3. Cargar Población de Dinosaurios Iniciales
        int carniCount = config.getPropiedadInt("parque.dinos.carnivoros", 10);
        for (int i = 1; i <= carniCount; i++) {
            dinosaurios.add(new Carnivoro("D-C" + i, "Rexy " + i, "T-Rex", 8));
        }

        int herbiCount = config.getPropiedadInt("parque.dinos.herbiovoros", 15);
        for (int i = 1; i <= herbiCount; i++) {
            dinosaurios.add(new Herbivoro("D-H" + i, "Bronto " + i, "Brachiosaurus", "Hojas Altas"));
        }
    }

    public void moverTuristasAleatoriamente(int pasoActual) {
        List<String> nombresZonas = new ArrayList<>(zonas.keySet());
        double precioSouvenir = config.getPropiedadDouble("precio.souvenir", 50.0);

        for (Turista t : turistas) {
            String zonaDestinoNombre = nombresZonas.get(random.nextInt(nombresZonas.size()));
            
            if (!t.getZonaActual().equals(zonaDestinoNombre)) {
                Zona zonaOrigen = zonas.get(t.getZonaActual());
                Zona zonaDestino = zonas.get(zonaDestinoNombre);

                if (zonaDestino.agregarTurista(t)) {
                    zonaOrigen.removerTurista(t);
                    
                    if (zonaDestinoNombre.equals("Recinto Central") && random.nextBoolean()) {
                        if (t.cobrar(precioSouvenir)) {
                            ingresoRepo.guardarIngreso("Venta de Souvenir - " + t.getId(), precioSouvenir, pasoActual);
                            t.modificarSatisfaccion(10); 
                        }
                    }
                } else {
                    t.modificarSatisfaccion(-5);
                }
            }
        }
    }

    public void actualizarDinosaurios(int pasoActual) {
        for (Dinosaurio d : dinosaurios) {
            d.pasarTiempo();
            if (d.getHambre() > 70) {
    d.alimentar();
                double costoComida = d instanceof Carnivoro ? 80.0 : 30.0;
                gastoRepo.guardarGasto("Alimento Dinosaurio - " + d.getId(), costoComida, pasoActual);
            }
        }
    }


    public void cobrarGastosOperativos(int pasoActual) {
double costoMantenimiento = config.getPropiedadDouble("costo.mantenimiento.planta", 200.0);
        gastoRepo.guardarGasto("Mantenimiento Eléctrico de Rejas", costoMantenimiento, pasoActual);
    }



    public List<Dinosaurio> getDinosaurios() { return dinosaurios; }
    public List<Turista> getTuristas() { return turistas; }
    public Map<String, Zona> getZonas() { return zonas; }
}