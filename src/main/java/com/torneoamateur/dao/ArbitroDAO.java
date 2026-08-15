package com.torneoamateur.dao;

import com.torneoamateur.conexion.ConexionBD;
import com.torneoamateur.modelo.Arbitro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (DAO) para la tabla `arbitro`.
 * Implementa las cuatro operaciones básicas: insertar, consultar,
 * actualizar y eliminar (CRUD).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class ArbitroDAO {

    public boolean insertar(Arbitro arbitro) {
        String sql = "INSERT INTO arbitro (id_campeonato, nombre, rol, licencia) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, arbitro.getIdCampeonato());
            sentencia.setString(2, arbitro.getNombre());
            sentencia.setString(3, arbitro.getRol());
            sentencia.setString(4, arbitro.getLicencia());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el árbitro: " + e.getMessage());
            return false;
        }
    }

    public List<Arbitro> consultarTodos() {
        List<Arbitro> arbitros = new ArrayList<>();
        String sql = "SELECT * FROM arbitro ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                arbitros.add(mapearArbitro(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los árbitros: " + e.getMessage());
        }
        return arbitros;
    }

    public Arbitro consultarPorId(int idArbitro) {
        String sql = "SELECT * FROM arbitro WHERE id_arbitro = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idArbitro);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearArbitro(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el árbitro: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Arbitro arbitro) {
        String sql = "UPDATE arbitro SET id_campeonato = ?, nombre = ?, rol = ?, licencia = ? "
                + "WHERE id_arbitro = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, arbitro.getIdCampeonato());
            sentencia.setString(2, arbitro.getNombre());
            sentencia.setString(3, arbitro.getRol());
            sentencia.setString(4, arbitro.getLicencia());
            sentencia.setInt(5, arbitro.getIdArbitro());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el árbitro: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idArbitro) {
        String sql = "DELETE FROM arbitro WHERE id_arbitro = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idArbitro);
            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el árbitro: " + e.getMessage());
            return false;
        }
    }

    private Arbitro mapearArbitro(ResultSet resultado) throws SQLException {
        return new Arbitro(
                resultado.getInt("id_arbitro"),
                resultado.getInt("id_campeonato"),
                resultado.getString("nombre"),
                resultado.getString("rol"),
                resultado.getString("licencia")
        );
    }
}
