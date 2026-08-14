package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Jugador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `jugadores`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class JugadorDAO {

    /** Inserta un jugador nuevo, asociado a un equipo existente. */
    public boolean insertar(Jugador jugador) {
        String sql = "INSERT INTO jugadores (nombre, posicion, dorsal, id_equipo) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, jugador.getNombre());
            sentencia.setString(2, jugador.getPosicion());
            sentencia.setInt(3, jugador.getDorsal());
            sentencia.setInt(4, jugador.getIdEquipo());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el jugador: " + e.getMessage());
            return false;
        }
    }

    /** Consulta y devuelve todos los jugadores registrados. */
    public List<Jugador> consultarTodos() {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "SELECT * FROM jugadores ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                jugadores.add(mapearJugador(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los jugadores: " + e.getMessage());
        }
        return jugadores;
    }

    /** Consulta un jugador puntual por su id. Devuelve null si no existe. */
    public Jugador consultarPorId(int idJugador) {
        String sql = "SELECT * FROM jugadores WHERE id_jugador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idJugador);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearJugador(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el jugador: " + e.getMessage());
        }
        return null;
    }

    /** Consulta todos los jugadores que pertenecen a un equipo determinado. */
    public List<Jugador> consultarPorEquipo(int idEquipo) {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "SELECT * FROM jugadores WHERE id_equipo = ? ORDER BY dorsal";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idEquipo);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    jugadores.add(mapearJugador(resultado));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los jugadores del equipo: " + e.getMessage());
        }
        return jugadores;
    }

    /** Actualiza todos los campos de un jugador existente, según su id. */
    public boolean actualizar(Jugador jugador) {
        String sql = "UPDATE jugadores SET nombre = ?, posicion = ?, dorsal = ?, id_equipo = ? "
                + "WHERE id_jugador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, jugador.getNombre());
            sentencia.setString(2, jugador.getPosicion());
            sentencia.setInt(3, jugador.getDorsal());
            sentencia.setInt(4, jugador.getIdEquipo());
            sentencia.setInt(5, jugador.getIdJugador());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el jugador: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un jugador por su id. Devuelve true si se borró algún registro. */
    public boolean eliminar(int idJugador) {
        String sql = "DELETE FROM jugadores WHERE id_jugador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idJugador);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el jugador: " + e.getMessage());
            return false;
        }
    }

    /** Convierte la fila actual de un ResultSet en un objeto Jugador. */
    private Jugador mapearJugador(ResultSet resultado) throws SQLException {
        return new Jugador(
                resultado.getInt("id_jugador"),
                resultado.getString("nombre"),
                resultado.getString("posicion"),
                resultado.getInt("dorsal"),
                resultado.getInt("id_equipo")
        );
    }
}
