package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Goleador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `goleador`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class GoleadorDAO {

    public boolean insertar(Goleador goleador) {
        String sql = "INSERT INTO goleador (id_jugador, id_partido, goles) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, goleador.getIdJugador());
            sentencia.setInt(2, goleador.getIdPartido());
            sentencia.setInt(3, goleador.getGoles());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el goleador: " + e.getMessage());
            return false;
        }
    }

    public List<Goleador> consultarTodos() {
        List<Goleador> goleadores = new ArrayList<>();
        String sql = "SELECT * FROM goleador";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                goleadores.add(mapearGoleador(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los goleadores: " + e.getMessage());
        }
        return goleadores;
    }

    public Goleador consultarPorId(int idGoleador) {
        String sql = "SELECT * FROM goleador WHERE id_goleador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idGoleador);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearGoleador(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el goleador: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Goleador goleador) {
        String sql = "UPDATE goleador SET id_jugador = ?, id_partido = ?, goles = ? WHERE id_goleador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, goleador.getIdJugador());
            sentencia.setInt(2, goleador.getIdPartido());
            sentencia.setInt(3, goleador.getGoles());
            sentencia.setInt(4, goleador.getIdGoleador());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el goleador: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idGoleador) {
        String sql = "DELETE FROM goleador WHERE id_goleador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idGoleador);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el goleador: " + e.getMessage());
            return false;
        }
    }

    private Goleador mapearGoleador(ResultSet resultado) throws SQLException {
        return new Goleador(
                resultado.getInt("id_goleador"),
                resultado.getInt("id_jugador"),
                resultado.getInt("id_partido"),
                resultado.getInt("goles")
        );
    }
}
