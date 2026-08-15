package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.TablaPosicion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `tabla_posiciones`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class TablaPosicionesDAO {

    public boolean insertar(TablaPosicion posicion) {
        String sql = "INSERT INTO tabla_posiciones (id_campeonato, id_equipo, puntos, partidos_jugados, "
                + "partidos_ganados, partidos_empatados, partidos_perdidos, goles_favor, goles_contra) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, posicion.getIdCampeonato());
            sentencia.setInt(2, posicion.getIdEquipo());
            sentencia.setInt(3, posicion.getPuntos());
            sentencia.setInt(4, posicion.getPartidosJugados());
            sentencia.setInt(5, posicion.getPartidosGanados());
            sentencia.setInt(6, posicion.getPartidosEmpatados());
            sentencia.setInt(7, posicion.getPartidosPerdidos());
            sentencia.setInt(8, posicion.getGolesFavor());
            sentencia.setInt(9, posicion.getGolesContra());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar la posición: " + e.getMessage());
            return false;
        }
    }

    public List<TablaPosicion> consultarTodos() {
        List<TablaPosicion> posiciones = new ArrayList<>();
        String sql = "SELECT * FROM tabla_posiciones ORDER BY puntos DESC";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                posiciones.add(mapearPosicion(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar las posiciones: " + e.getMessage());
        }
        return posiciones;
    }

    /** Consulta la tabla de posiciones de un campeonato, ordenada por puntos. */
    public List<TablaPosicion> consultarPorCampeonato(int idCampeonato) {
        List<TablaPosicion> posiciones = new ArrayList<>();
        String sql = "SELECT * FROM tabla_posiciones WHERE id_campeonato = ? ORDER BY puntos DESC";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCampeonato);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    posiciones.add(mapearPosicion(resultado));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar la tabla de posiciones: " + e.getMessage());
        }
        return posiciones;
    }

    public TablaPosicion consultarPorId(int idPosicion) {
        String sql = "SELECT * FROM tabla_posiciones WHERE id_posicion = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idPosicion);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearPosicion(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar la posición: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(TablaPosicion posicion) {
        String sql = "UPDATE tabla_posiciones SET id_campeonato = ?, id_equipo = ?, puntos = ?, "
                + "partidos_jugados = ?, partidos_ganados = ?, partidos_empatados = ?, "
                + "partidos_perdidos = ?, goles_favor = ?, goles_contra = ? WHERE id_posicion = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, posicion.getIdCampeonato());
            sentencia.setInt(2, posicion.getIdEquipo());
            sentencia.setInt(3, posicion.getPuntos());
            sentencia.setInt(4, posicion.getPartidosJugados());
            sentencia.setInt(5, posicion.getPartidosGanados());
            sentencia.setInt(6, posicion.getPartidosEmpatados());
            sentencia.setInt(7, posicion.getPartidosPerdidos());
            sentencia.setInt(8, posicion.getGolesFavor());
            sentencia.setInt(9, posicion.getGolesContra());
            sentencia.setInt(10, posicion.getIdPosicion());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar la posición: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idPosicion) {
        String sql = "DELETE FROM tabla_posiciones WHERE id_posicion = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idPosicion);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar la posición: " + e.getMessage());
            return false;
        }
    }

    private TablaPosicion mapearPosicion(ResultSet resultado) throws SQLException {
        return new TablaPosicion(
                resultado.getInt("id_posicion"),
                resultado.getInt("id_campeonato"),
                resultado.getInt("id_equipo"),
                resultado.getInt("puntos"),
                resultado.getInt("partidos_jugados"),
                resultado.getInt("partidos_ganados"),
                resultado.getInt("partidos_empatados"),
                resultado.getInt("partidos_perdidos"),
                resultado.getInt("goles_favor"),
                resultado.getInt("goles_contra")
        );
    }
}
