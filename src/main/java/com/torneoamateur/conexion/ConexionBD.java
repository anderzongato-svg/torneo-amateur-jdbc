package com.torneoamateur.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/resultados_deportivos";
    private static final String USUARIO = "torneo_app";
    private static final String CONTRASENA = "Torneo1234";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CONTRASENA);

            System.out.println("Conexión exitosa a la base de datos.");

            return conexion;

        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos.");
            System.out.println(e.getMessage());
            return null;
        }
    }
}