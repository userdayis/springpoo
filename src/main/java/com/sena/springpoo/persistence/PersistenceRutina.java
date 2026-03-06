package com.sena.springpoo.persistence;

import com.sena.springpoo.models.Rutina;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PersistenceRutina {

    private Connection conexion;

    public PersistenceRutina() {
        this.conexion = Conexion.getConexion();
    }

    public boolean save(Rutina rutina) {
        String sql = "INSERT INTO routines (id_del_entrenador, nombre, objetivo, nivel, descripcion, duracion_minutos) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setInt(1, rutina.getIdEntrenador());
            stmt.setString(2, rutina.getNombre());
            stmt.setString(3, rutina.getObjetivo());
            stmt.setString(4, rutina.getNivel());
            stmt.setString(5, rutina.getDescripcion());
            stmt.setInt(6, rutina.getDuracionMinutos());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }
}