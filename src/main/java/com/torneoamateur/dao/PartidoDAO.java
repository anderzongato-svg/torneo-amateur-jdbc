package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Partido;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `partido`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class PartidoDAO {

    /** Inserta un partido nuevo. Los goles inician en 0 y el estado en 'Programado'. */
    public boolean insertar(Partido partido) {
        String sql = "INSERT INTO partido (id_campeonato, id_equipo_local, id_equipo_visitante, fecha, "
                + "hora, goles_local, goles_visitante, estado) VALUES (?, ?, ?, ?, ?, 0, 0, 'Programado')";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, partido.getIdCampeonato());
            sentencia.setInt(2, partido.getIdEquipoLocal());
            sentencia.setInt(3, partido.getIdEquipoVisitante());
            sentencia.setDate(4, Date.valueOf(partido.getFecha()));
            sentencia.setTime(5, Time.valueOf(partido.getHora()));

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el partido: " + e.getMessage());
            return false;
        }
    }

    public List<Partido> consultarTodos() {
        List<Partido> partidos = new ArrayList<>();
        String sql = "SELECT * FROM partido ORDER BY fecha, hora";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                partidos.add(mapearPartido(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los partidos: " + e.getMessage());
        }
        return partidos;
    }

    public Partido consultarPorId(int idPartido) {
        String sql = "SELECT * FROM partido WHERE id_partido = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idPartido);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearPartido(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el partido: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza todos los campos de un partido, incluido el marcador y el estado. */
    public boolean actualizar(Partido partido) {
        String sql = "UPDATE partido SET id_campeonato = ?, id_equipo_local = ?, id_equipo_visitante = ?, "
                + "fecha = ?, hora = ?, goles_local = ?, goles_visitante = ?, estado = ? WHERE id_partido = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, partido.getIdCampeonato());
            sentencia.setInt(2, partido.getIdEquipoLocal());
            sentencia.setInt(3, partido.getIdEquipoVisitante());
            sentencia.setDate(4, Date.valueOf(partido.getFecha()));
            sentencia.setTime(5, Time.valueOf(partido.getHora()));
            sentencia.setInt(6, partido.getGolesLocal());
            sentencia.setInt(7, partido.getGolesVisitante());
            sentencia.setString(8, partido.getEstado());
            sentencia.setInt(9, partido.getIdPartido());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el partido: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un partido por su id.
     * Nota: si tiene goles registrados en `goleador`, la base de datos
     * rechazará el borrado por la llave foránea.
     */
    public boolean eliminar(int idPartido) {
        String sql = "DELETE FROM partido WHERE id_partido = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idPartido);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el partido: " + e.getMessage());
            return false;
        }
    }

    private Partido mapearPartido(ResultSet resultado) throws SQLException {
        return new Partido(
                resultado.getInt("id_partido"),
                resultado.getInt("id_campeonato"),
                resultado.getInt("id_equipo_local"),
                resultado.getInt("id_equipo_visitante"),
                resultado.getDate("fecha").toLocalDate(),
                resultado.getTime("hora").toLocalTime(),
                resultado.getInt("goles_local"),
                resultado.getInt("goles_visitante"),
                resultado.getString("estado")
        );
    }
}
