package com.parque.dinos.simulation;

import com.parque.dinos.repository.EventoRepository;
import com.parque.dinos.service.ParqueService;
import com.parque.dinos.model.Turista;
import com.parque.dinos.model.Dinosaurio;
import com.parque.dinos.model.Zona;

import java.util.List;
import java.util.Random;

        public class SimulationEngine {
            private ParqueService parqueService;
            private EventoRepository eventoRepo;
            private int pasoActual;
            private Random random;

                public SimulationEngine(ParqueService parqueService) {
                this.parqueService = parqueService;
                this.eventoRepo = new EventoRepository();
                this.pasoActual = 0;
                this.random = new Random();
            }

                    public void ejecutarPaso() {
                        this.pasoActual++;
                        System.out.println("\n==================================================");
                        System.out.println("====== SIMULACIÓN PARQUE - PASO DE TIEMPO: #" + pasoActual + " ======");
                        System.out.println("==================================================");

                        parqueService.moverTuristasAleatoriamente(pasoActual);
                        parqueService.cobrarGastosOperativos(pasoActual);

                        parqueService.actualizarDinosaurios(pasoActual);

                        if (random.nextInt(100) < 30) {
                            dispararEventoAleatorio();
                        } else {
                            System.out.println("[Estatus] El parque opera con total normalidad y calma.");
                        }

                        mostrarReporteConsola();
                    }

            private void dispararEventoAleatorio() {
                int tipo = random.nextInt(3); 
                List<Turista> turistas = parqueService.getTuristas();

                switch (tipo) {
                    case 0:
                        System.out.println("\n🚨 [ALERTA] ¡Falla en la Planta Eléctrica! Las rejas pierden potencia.");
                        eventoRepo.guardarEvento("APAGÓN", "Falla en los generadores principales de la planta.", pasoActual);
                        for (Turista t : turistas) {
                            t.modificarSatisfaccion(-20);
                        }
                        break;

                    case 1:
                        System.out.println("\n🦖 [PELIGRO] ¡Un dinosaurio ha roto la contención y se ha escapado!");
                        List<Dinosaurio> dinos = parqueService.getDinosaurios();
                        if (!dinos.isEmpty()) {
                            Dinosaurio escapado = dinos.get(random.nextInt(dinos.size()));
                            escapado.setEscapado(true);
                            System.out.println("⚠ Código Rojo: El especimen " + escapado.getNombre() + " (" + escapado.getEspecie() + ") está libre.");
                            eventoRepo.guardarEvento("ESCAPE_DINOSAURIO", "Escape detectado del especimen: " + escapado.getId(), pasoActual);
                        }
                        for (Turista t : turistas) {
                            t.modificarSatisfaccion(-40);
                        }
                        break;

                    case 2:
                        System.out.println("\n🌧 [CLIMA] Una tormenta tropical azota la isla. Se restringe el paso a zonas abiertas.");
                        eventoRepo.guardarEvento("CLIMA_ADVERSO", "Tormenta eléctrica severa sobre el parque.", pasoActual);
                        for (Turista t : turistas) {
                            t.modificarSatisfaccion(-10);
                        }
                        break;
                }
            }

                        private void mostrarReporteConsola() {
                            System.out.println("\n--- DETALLE DE OCUPACIÓN POR ZONAS ---");
                            for (Zona z : parqueService.getZonas().values()) {
                                System.out.printf(" * %-35s | Ocupación: %d/%d turistas.\n", 
                                    z.getNombre(), z.getOcupacionActual(), z.getCapacidadMaxima());
                            }

                             double promedioSatisfaccion = parqueService.getTuristas().stream()
                                    .mapToInt(Turista::getSatisfaccion)
                                    .average()
                                    .orElse(0.0);

                            System.out.println("\n--- INDICADORES GLOBALES ---");
                            System.out.printf(" * Total Turistas Activos: %d\n", parqueService.getTuristas().size());
                            System.out.printf(" * Nivel de Satisfacción Promedio: %.2f%%\n", promedioSatisfaccion);
                            System.out.println("==================================================\n");
                        }

                        public int getPasoActual() { return pasoActual; }
        }