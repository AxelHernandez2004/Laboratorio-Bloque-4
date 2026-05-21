package com.parque.dinos.repository;

import com.parque.dinos.config.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;



public class EventoRepository {

    public void guardarEvento(String tipoEvento, String descripcion, int pasoSimulacion) {
        String sql = "INSERT INTO HISTORIAL_EVENTOS (tipo_evento, descripcion, paso_simulacion) VALUES (?, ?, ?)";

            try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tipoEvento);
            pstmt.setString(2, descripcion);
            pstmt.setInt(3, pasoSimulacion);
            pstmt.executeUpdate();
            
                } catch (SQLException e) {
                    System.err.println("Error al guardar evento en la BD: " + e.getMessage());
                }
            }
}