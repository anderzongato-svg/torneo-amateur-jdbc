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
 * Acceso a datos (DAO) para la tabla `equipos`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class EquipoDAO {

    /** Inserta un equipo nuevo. Los contadores de partidos/goles inician en 0. */
    public boolean insertar(Equipo equipo) {
        String sql = "INSERT INTO equipos (nombre, grupo, anio_fundacion, partidos_jugados, "
                + "partidos_ganados, partidos_empatados, partidos_perdidos, goles_favor, goles_contra) "
                + "VALUES (?, ?, ?, 0, 0, 0, 0, 0, 0)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, equipo.getNombre());
            sentencia.setString(2, equipo.getGrupo());
            sentencia.setInt(3, equipo.getAnioFundacion());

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
        String sql = "SELECT * FROM equipos ORDER BY nombre";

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

    /** Consulta un equipo puntual por su id. Devuelve null si no existe. */
    public Equipo consultarPorId(int idEquipo) {
        String sql = "SELECT * FROM equipos WHERE id_equipo = ?";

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
        String sql = "UPDATE equipos SET nombre = ?, grupo = ?, anio_fundacion = ?, "
                + "partidos_jugados = ?, partidos_ganados = ?, partidos_empatados = ?, "
                + "partidos_perdidos = ?, goles_favor = ?, goles_contra = ? WHERE id_equipo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, equipo.getNombre());
            sentencia.setString(2, equipo.getGrupo());
            sentencia.setInt(3, equipo.getAnioFundacion());
            sentencia.setInt(4, equipo.getPartidosJugados());
            sentencia.setInt(5, equipo.getPartidosGanados());
            sentencia.setInt(6, equipo.getPartidosEmpatados());
            sentencia.setInt(7, equipo.getPartidosPerdidos());
            sentencia.setInt(8, equipo.getGolesFavor());
            sentencia.setInt(9, equipo.getGolesContra());
            sentencia.setInt(10, equipo.getIdEquipo());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el equipo: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un equipo por su id. Devuelve true si se borró algún registro. */
    public boolean eliminar(int idEquipo) {
        String sql = "DELETE FROM equipos WHERE id_equipo = ?";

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
                resultado.getString("nombre"),
                resultado.getString("grupo"),
                resultado.getInt("anio_fundacion"),
                resultado.getInt("partidos_jugados"),
                resultado.getInt("partidos_ganados"),
                resultado.getInt("partidos_empatados"),
                resultado.getInt("partidos_perdidos"),
                resultado.getInt("goles_favor"),
                resultado.getInt("goles_contra")
        );
    }
}
