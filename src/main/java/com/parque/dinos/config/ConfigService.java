package com.parque.dinos.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigService {
    private static ConfigService instancia;
    private Properties properties;

        private ConfigService() {
            properties = new Properties();
            try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
                if (input == null) {
                    System.out.println("Lo siento, no se pudo encontrar config.properties. Usando valores por defecto.");
                    return;
                }
                properties.load(input);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
    }



            // Implementación de Singleton
            public static ConfigService getInstancia() {
                if (instancia == null) {
                    instancia = new ConfigService();
                }
                return instancia;
            }

                public String getPropiedad(String clave, String valorPorDefecto) {
                    return properties.getProperty(clave, valorPorDefecto);
                }

                    public int getPropiedadInt(String clave, int valorPorDefecto) {
                        String valor = properties.getProperty(clave);
                        return valor != null ? Integer.parseInt(valor) : valorPorDefecto;
                    }

            public double getPropiedadDouble(String clave, double valorPorDefecto) {
                String valor = properties.getProperty(clave);
                return valor != null ? Double.parseDouble(valor) : valorPorDefecto;
            }
            
}