package com.torneoamateur.modelo;

/**
 * Modelo que representa un equipo del Torneo Primera Málaga.
 * Corresponde a la tabla `equipos` de la base de datos resultados_deportivos.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Equipo {

    private int idEquipo;
    private String nombre;
    private String grupo;
    private int anioFundacion;
    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;
    private int golesFavor;
    private int golesContra;

    public Equipo() {
    }

    /** Constructor para crear un equipo nuevo (sin id, aún no insertado). */
    public Equipo(String nombre, String grupo, int anioFundacion) {
        this.nombre = nombre;
        this.grupo = grupo;
        this.anioFundacion = anioFundacion;
    }

    /** Constructor completo, usado al leer un registro desde la base de datos. */
    public Equipo(int idEquipo, String nombre, String grupo, int anioFundacion,
                  int partidosJugados, int partidosGanados, int partidosEmpatados,
                  int partidosPerdidos, int golesFavor, int golesContra) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.grupo = grupo;
        this.anioFundacion = anioFundacion;
        this.partidosJugados = partidosJugados;
        this.partidosGanados = partidosGanados;
        this.partidosEmpatados = partidosEmpatados;
        this.partidosPerdidos = partidosPerdidos;
        this.golesFavor = golesFavor;
        this.golesContra = golesContra;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public void setAnioFundacion(int anioFundacion) {
        this.anioFundacion = anioFundacion;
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
        return "Equipo{" +
                "idEquipo=" + idEquipo +
                ", nombre='" + nombre + '\'' +
                ", grupo='" + grupo + '\'' +
                ", anioFundacion=" + anioFundacion +
                ", partidosJugados=" + partidosJugados +
                ", partidosGanados=" + partidosGanados +
                ", partidosEmpatados=" + partidosEmpatados +
                ", partidosPerdidos=" + partidosPerdidos +
                ", golesFavor=" + golesFavor +
                ", golesContra=" + golesContra +
                '}';
    }
}
