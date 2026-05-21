package com.parque.dinos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;

        public class ConexionDB {
            private static final String URL = "jdbc:h2:mem:parquedinos;DB_CLOSE_DELAY=-1";
            private static final String USER = "sa";
            private static final String PASSWORD = "";
            private static Connection conexion;

            public static Connection getConexion() throws SQLException {
                if (conexion == null || conexion.isClosed()) {
                    conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                }
                return conexion;
            }

                // Inicializa la BD
                public static void inicializarBaseDatos() {
                    try (Connection conn = getConexion()) {
                        Database database = DatabaseFactory.getInstance()
                            .findCorrectDatabaseImplementation(new JdbcConnection(conn));
                        
                        Liquibase liquibase = new Liquibase("db/changelog/db.changelog-master.xml", 
                            new ClassLoaderResourceAccessor(), database);
                        
                        liquibase.update("");
                        System.out.println("¡Base de datos y tablas de Liquibase inicializadas con éxito!");
                    } catch (Exception e) {
                        System.err.println("Error al inicializar la base de datos con Liquibase: " + e.getMessage());
                        e.printStackTrace();
                    }
            }
        }