package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Jugador;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `jugador`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class JugadorDAO {

    /** Inserta un jugador nuevo, asociado a un equipo existente. */
    public boolean insertar(Jugador jugador) {
        String sql = "INSERT INTO jugador (id_equipo, nombre, posicion, numero_camiseta, fecha_nacimiento) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, jugador.getIdEquipo());
            sentencia.setString(2, jugador.getNombre());
            sentencia.setString(3, jugador.getPosicion());
            sentencia.setInt(4, jugador.getNumeroCamiseta());
            setFechaNacimiento(sentencia, 5, jugador);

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
        String sql = "SELECT * FROM jugador ORDER BY nombre";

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
        String sql = "SELECT * FROM jugador WHERE id_jugador = ?";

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
        String sql = "SELECT * FROM jugador WHERE id_equipo = ? ORDER BY numero_camiseta";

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
        String sql = "UPDATE jugador SET id_equipo = ?, nombre = ?, posicion = ?, "
                + "numero_camiseta = ?, fecha_nacimiento = ? WHERE id_jugador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, jugador.getIdEquipo());
            sentencia.setString(2, jugador.getNombre());
            sentencia.setString(3, jugador.getPosicion());
            sentencia.setInt(4, jugador.getNumeroCamiseta());
            setFechaNacimiento(sentencia, 5, jugador);
            sentencia.setInt(6, jugador.getIdJugador());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el jugador: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un jugador por su id. Devuelve true si se borró algún registro.
     * Nota: si el jugador tiene goles registrados en `goleador`, la base de
     * datos rechazará el borrado por la llave foránea.
     */
    public boolean eliminar(int idJugador) {
        String sql = "DELETE FROM jugador WHERE id_jugador = ?";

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

    /** Asigna la fecha de nacimiento al PreparedStatement, o NULL si el jugador no la tiene. */
    private void setFechaNacimiento(PreparedStatement sentencia, int indice, Jugador jugador) throws SQLException {
        if (jugador.getFechaNacimiento() != null) {
            sentencia.setDate(indice, Date.valueOf(jugador.getFechaNacimiento()));
        } else {
            sentencia.setNull(indice, Types.DATE);
        }
    }

    /** Convierte la fila actual de un ResultSet en un objeto Jugador. */
    private Jugador mapearJugador(ResultSet resultado) throws SQLException {
        Date fecha = resultado.getDate("fecha_nacimiento");
        return new Jugador(
                resultado.getInt("id_jugador"),
                resultado.getInt("id_equipo"),
                resultado.getString("nombre"),
                resultado.getString("posicion"),
                resultado.getInt("numero_camiseta"),
                fecha != null ? fecha.toLocalDate() : null
        );
    }
}
