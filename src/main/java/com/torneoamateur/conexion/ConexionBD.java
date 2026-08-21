package com.torneoamateur.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    private static final String ARCHIVO_PROPIEDADES = "db.properties";

    private static final String URL;
    private static final String USUARIO;
    private static final String CONTRASENA;

    static {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionBD.class.getClassLoader()
                .getResourceAsStream(ARCHIVO_PROPIEDADES)) {

            if (entrada == null) {
                throw new IllegalStateException(
                        "No se encontró " + ARCHIVO_PROPIEDADES
                        + ". Copie db.properties.example como db.properties y complete sus datos.");
            }
            propiedades.load(entrada);

        } catch (IOException e) {
            throw new IllegalStateException("Error al leer " + ARCHIVO_PROPIEDADES, e);
        }

        URL = propiedades.getProperty("db.url");
        USUARIO = propiedades.getProperty("db.usuario");
        CONTRASENA = propiedades.getProperty("db.contrasena");
    }

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a la base de datos.");
            return conexion;

        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos.");
            System.out.println(e.getMessage());
            return null;
        }
    }
}