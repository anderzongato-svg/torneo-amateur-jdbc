package com.torneoamateur.modelo;

/**
 * Modelo que representa el registro de goles de un jugador en un partido.
 * Corresponde a la tabla `goleador` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Goleador {

    private int idGoleador;
    private int idJugador;
    private int idPartido;
    private int goles;

    public Goleador() {
    }

    public Goleador(int idJugador, int idPartido, int goles) {
        this.idJugador = idJugador;
        this.idPartido = idPartido;
        this.goles = goles;
    }

    public Goleador(int idGoleador, int idJugador, int idPartido, int goles) {
        this.idGoleador = idGoleador;
        this.idJugador = idJugador;
        this.idPartido = idPartido;
        this.goles = goles;
    }

    public int getIdGoleador() {
        return idGoleador;
    }

    public void setIdGoleador(int idGoleador) {
        this.idGoleador = idGoleador;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public int getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(int idPartido) {
        this.idPartido = idPartido;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    @Override
    public String toString() {
        return "Goleador{" +
                "idGoleador=" + idGoleador +
                ", idJugador=" + idJugador +
                ", idPartido=" + idPartido +
                ", goles=" + goles +
                '}';
    }
}
