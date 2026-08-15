package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Campeonato;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `campeonato`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class CampeonatoDAO {

    public boolean insertar(Campeonato campeonato) {
        String sql = "INSERT INTO campeonato (nombre, fecha_inicio, fecha_fin, sede, categoria) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, campeonato.getNombre());
            sentencia.setDate(2, Date.valueOf(campeonato.getFechaInicio()));
            sentencia.setDate(3, Date.valueOf(campeonato.getFechaFin()));
            sentencia.setString(4, campeonato.getSede());
            sentencia.setString(5, campeonato.getCategoria());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el campeonato: " + e.getMessage());
            return false;
        }
    }

    public List<Campeonato> consultarTodos() {
        List<Campeonato> campeonatos = new ArrayList<>();
        String sql = "SELECT * FROM campeonato ORDER BY fecha_inicio";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                campeonatos.add(mapearCampeonato(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los campeonatos: " + e.getMessage());
        }
        return campeonatos;
    }

    public Campeonato consultarPorId(int idCampeonato) {
        String sql = "SELECT * FROM campeonato WHERE id_campeonato = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCampeonato);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearCampeonato(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el campeonato: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Campeonato campeonato) {
        String sql = "UPDATE campeonato SET nombre = ?, fecha_inicio = ?, fecha_fin = ?, sede = ?, "
                + "categoria = ? WHERE id_campeonato = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, campeonato.getNombre());
            sentencia.setDate(2, Date.valueOf(campeonato.getFechaInicio()));
            sentencia.setDate(3, Date.valueOf(campeonato.getFechaFin()));
            sentencia.setString(4, campeonato.getSede());
            sentencia.setString(5, campeonato.getCategoria());
            sentencia.setInt(6, campeonato.getIdCampeonato());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el campeonato: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un campeonato por su id.
     * Nota: si tiene equipos, partidos, árbitros o sugerencias asociadas,
     * la base de datos rechazará el borrado por las llaves foráneas.
     */
    public boolean eliminar(int idCampeonato) {
        String sql = "DELETE FROM campeonato WHERE id_campeonato = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCampeonato);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el campeonato: " + e.getMessage());
            return false;
        }
    }

    private Campeonato mapearCampeonato(ResultSet resultado) throws SQLException {
        return new Campeonato(
                resultado.getInt("id_campeonato"),
                resultado.getString("nombre"),
                resultado.getDate("fecha_inicio").toLocalDate(),
                resultado.getDate("fecha_fin").toLocalDate(),
                resultado.getString("sede"),
                resultado.getString("categoria")
        );
    }
}
