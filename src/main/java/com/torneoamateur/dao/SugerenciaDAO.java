package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Sugerencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `sugerencia`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class SugerenciaDAO {

    /** Inserta una sugerencia nueva; fecha_envio la asigna la base de datos automáticamente. */
    public boolean insertar(Sugerencia sugerencia) {
        String sql = "INSERT INTO sugerencia (id_campeonato, nombre_usuario, mensaje) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, sugerencia.getIdCampeonato());
            sentencia.setString(2, sugerencia.getNombreUsuario());
            sentencia.setString(3, sugerencia.getMensaje());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar la sugerencia: " + e.getMessage());
            return false;
        }
    }

    public List<Sugerencia> consultarTodos() {
        List<Sugerencia> sugerencias = new ArrayList<>();
        String sql = "SELECT * FROM sugerencia ORDER BY fecha_envio DESC";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                sugerencias.add(mapearSugerencia(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar las sugerencias: " + e.getMessage());
        }
        return sugerencias;
    }

    public Sugerencia consultarPorId(int idSugerencia) {
        String sql = "SELECT * FROM sugerencia WHERE id_sugerencia = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idSugerencia);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearSugerencia(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar la sugerencia: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza el contenido de una sugerencia (no modifica la fecha de envío original). */
    public boolean actualizar(Sugerencia sugerencia) {
        String sql = "UPDATE sugerencia SET id_campeonato = ?, nombre_usuario = ?, mensaje = ? "
                + "WHERE id_sugerencia = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, sugerencia.getIdCampeonato());
            sentencia.setString(2, sugerencia.getNombreUsuario());
            sentencia.setString(3, sugerencia.getMensaje());
            sentencia.setInt(4, sugerencia.getIdSugerencia());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar la sugerencia: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idSugerencia) {
        String sql = "DELETE FROM sugerencia WHERE id_sugerencia = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idSugerencia);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar la sugerencia: " + e.getMessage());
            return false;
        }
    }

    private Sugerencia mapearSugerencia(ResultSet resultado) throws SQLException {
        Timestamp fecha = resultado.getTimestamp("fecha_envio");
        return new Sugerencia(
                resultado.getInt("id_sugerencia"),
                resultado.getInt("id_campeonato"),
                resultado.getString("nombre_usuario"),
                resultado.getString("mensaje"),
                fecha != null ? fecha.toLocalDateTime() : null
        );
    }
}
