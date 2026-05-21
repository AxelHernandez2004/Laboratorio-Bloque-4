package com.parque.dinos.repository;

import com.parque.dinos.config.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class IngresoRepository {


    public void guardarIngreso(String concepto, double monto, int pasoSimulacion) {
        String sql = "INSERT INTO INGRESOS (concepto, monto, paso_simulacion) VALUES (?, ?, ?)";
        
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
    
                

            pstmt.setString(1, concepto);
            pstmt.setDouble(2, monto);
            pstmt.setInt(3, pasoSimulacion);
            pstmt.executeUpdate();
            
                } catch (SQLException e) {
                    System.err.println("Error al guardar ingreso en la BD: " + e.getMessage());
                }
    }
}