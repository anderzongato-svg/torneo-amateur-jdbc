package com.torneoamateur.modelo;

/**
 * Modelo que representa la posición de un equipo en la tabla de un campeonato.
 * Corresponde a la tabla `tabla_posiciones` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class TablaPosicion {

    private int idPosicion;
    private int idCampeonato;
    private int idEquipo;
    private int puntos;
    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;
    private int golesFavor;
    private int golesContra;

    public TablaPosicion() {
    }

    public TablaPosicion(int idCampeonato, int idEquipo, int puntos, int partidosJugados,
                          int partidosGanados, int partidosEmpatados, int partidosPerdidos,
                          int golesFavor, int golesContra) {
        this.idCampeonato = idCampeonato;
        this.idEquipo = idEquipo;
        this.puntos = puntos;
        this.partidosJugados = partidosJugados;
        this.partidosGanados = partidosGanados;
        this.partidosEmpatados = partidosEmpatados;
        this.partidosPerdidos = partidosPerdidos;
        this.golesFavor = golesFavor;
        this.golesContra = golesContra;
    }

    public TablaPosicion(int idPosicion, int idCampeonato, int idEquipo, int puntos, int partidosJugados,
                          int partidosGanados, int partidosEmpatados, int partidosPerdidos,
                          int golesFavor, int golesContra) {
        this.idPosicion = idPosicion;
        this.idCampeonato = idCampeonato;
        this.idEquipo = idEquipo;
        this.puntos = puntos;
        this.partidosJugados = partidosJugados;
        this.partidosGanados = partidosGanados;
        this.partidosEmpatados = partidosEmpatados;
        this.partidosPerdidos = partidosPerdidos;
        this.golesFavor = golesFavor;
        this.golesContra = golesContra;
    }

    public int getIdPosicion() {
        return idPosicion;
    }

    public void setIdPosicion(int idPosicion) {
        this.idPosicion = idPosicion;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public void setPartidosJugados(int partidosJugados) {
        this.partidosJugados = partidosJugados;
    }

    public int getPartidosGanados() {
        return partidosGanados;
    }

    public void setPartidosGanados(int partidosGanados) {
        this.partidosGanados = partidosGanados;
    }

    public int getPartidosEmpatados() {
        return partidosEmpatados;
    }

    public void setPartidosEmpatados(int partidosEmpatados) {
        this.partidosEmpatados = partidosEmpatados;
    }

    public int getPartidosPerdidos() {
        return partidosPerdidos;
    }

    public void setPartidosPerdidos(int partidosPerdidos) {
        this.partidosPerdidos = partidosPerdidos;
    }

    public int getGolesFavor() {
        return golesFavor;
    }

    public void setGolesFavor(int golesFavor) {
        this.golesFavor = golesFavor;
    }

    public int getGolesContra() {
        return golesContra;
    }

    public void setGolesContra(int golesContra) {
        this.golesContra = golesContra;
    }

    @Override
    public String toString() {
        return "TablaPosicion{" +
                "idPosicion=" + idPosicion +
                ", idCampeonato=" + idCampeonato +
                ", idEquipo=" + idEquipo +
                ", puntos=" + puntos +
                ", partidosJugados=" + partidosJugados +
                ", partidosGanados=" + partidosGanados +
                ", partidosEmpatados=" + partidosEmpatados +
                ", partidosPerdidos=" + partidosPerdidos +
                ", golesFavor=" + golesFavor +
                ", golesContra=" + golesContra +
                '}';
    }
}
