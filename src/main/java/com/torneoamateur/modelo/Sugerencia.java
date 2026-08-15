package com.torneoamateur.modelo;

import java.time.LocalDateTime;

/**
 * Modelo que representa una sugerencia enviada por un usuario.
 * Corresponde a la tabla `sugerencia` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Sugerencia {

    private int idSugerencia;
    private int idCampeonato;
    private String nombreUsuario;
    private String mensaje;
    private LocalDateTime fechaEnvio;

    public Sugerencia() {
    }

    /** Constructor para una sugerencia nueva; fecha_envio la asigna la base de datos automáticamente. */
    public Sugerencia(int idCampeonato, String nombreUsuario, String mensaje) {
        this.idCampeonato = idCampeonato;
        this.nombreUsuario = nombreUsuario;
        this.mensaje = mensaje;
    }

    public Sugerencia(int idSugerencia, int idCampeonato, String nombreUsuario, String mensaje,
                       LocalDateTime fechaEnvio) {
        this.idSugerencia = idSugerencia;
        this.idCampeonato = idCampeonato;
        this.nombreUsuario = nombreUsuario;
        this.mensaje = mensaje;
        this.fechaEnvio = fechaEnvio;
    }

    public int getIdSugerencia() {
        return idSugerencia;
    }

    public void setIdSugerencia(int idSugerencia) {
        this.idSugerencia = idSugerencia;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    @Override
    public String toString() {
        return "Sugerencia{" +
                "idSugerencia=" + idSugerencia +
                ", idCampeonato=" + idCampeonato +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", mensaje='" + mensaje + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                '}';
    }
}
