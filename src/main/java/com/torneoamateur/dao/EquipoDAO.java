package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Equipo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `equipo`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class EquipoDAO {

    /** Inserta un equipo nuevo, asociado a un campeonato existente. */
    public boolean insertar(Equipo equipo) {
        String sql = "INSERT INTO equipo (id_campeonato, nombre, ciudad, dt, colores, estadio) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, equipo.getIdCampeonato());
            sentencia.setString(2, equipo.getNombre());
            sentencia.setString(3, equipo.getCiudad());
            sentencia.setString(4, equipo.getDt());
            sentencia.setString(5, equipo.getColores());
            sentencia.setString(6, equipo.getEstadio());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el equipo: " + e.getMessage());
            return false;
        }
    }

    /** Consulta y devuelve todos los equipos registrados. */
    public List<Equipo> consultarTodos() {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT * FROM equipo ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                equipos.add(mapearEquipo(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los equipos: " + e.getMessage());
        }
        return equipos;
    }

    /** Consulta todos los equipos que pertenecen a un campeonato determinado. */
    public List<Equipo> consultarPorCampeonato(int idCampeonato) {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT * FROM equipo WHERE id_campeonato = ? ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCampeonato);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    equipos.add(mapearEquipo(resultado));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los equipos del campeonato: " + e.getMessage());
        }
        return equipos;
    }

    /** Consulta un equipo puntual por su id. Devuelve null si no existe. */
    public Equipo consultarPorId(int idEquipo) {
        String sql = "SELECT * FROM equipo WHERE id_equipo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idEquipo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearEquipo(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el equipo: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza todos los campos de un equipo existente, según su id. */
    public boolean actualizar(Equipo equipo) {
        String sql = "UPDATE equipo SET id_campeonato = ?, nombre = ?, ciudad = ?, dt = ?, "
                + "colores = ?, estadio = ? WHERE id_equipo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, equipo.getIdCampeonato());
            sentencia.setString(2, equipo.getNombre());
            sentencia.setString(3, equipo.getCiudad());
            sentencia.setString(4, equipo.getDt());
            sentencia.setString(5, equipo.getColores());
            sentencia.setString(6, equipo.getEstadio());
            sentencia.setInt(7, equipo.getIdEquipo());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el equipo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un equipo por su id. Devuelve true si se borró algún registro.
     * Nota: si el equipo tiene jugadores, partidos o posiciones asociadas,
     * la base de datos rechazará el borrado por las llaves foráneas.
     */
    public boolean eliminar(int idEquipo) {
        String sql = "DELETE FROM equipo WHERE id_equipo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idEquipo);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el equipo: " + e.getMessage());
            return false;
        }
    }

    /** Convierte la fila actual de un ResultSet en un objeto Equipo. */
    private Equipo mapearEquipo(ResultSet resultado) throws SQLException {
        return new Equipo(
                resultado.getInt("id_equipo"),
                resultado.getInt("id_campeonato"),
                resultado.getString("nombre"),
                resultado.getString("ciudad"),
                resultado.getString("dt"),
                resultado.getString("colores"),
                resultado.getString("estadio")
        );
    }
}
