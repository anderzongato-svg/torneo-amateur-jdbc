package com.torneoamateur.modelo;

/**
 * Modelo que representa un jugador del Torneo Primera Málaga.
 * Corresponde a la tabla `jugadores` de la base de datos resultados_deportivos.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Jugador {

    private int idJugador;
    private String nombre;
    private String posicion;
    private int dorsal;
    private int idEquipo;

    public Jugador() {
    }

    /** Constructor para crear un jugador nuevo (sin id, aún no insertado). */
    public Jugador(String nombre, String posicion, int dorsal, int idEquipo) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.dorsal = dorsal;
        this.idEquipo = idEquipo;
    }

    /** Constructor completo, usado al leer un registro desde la base de datos. */
    public Jugador(int idJugador, String nombre, String posicion, int dorsal, int idEquipo) {
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.posicion = posicion;
        this.dorsal = dorsal;
        this.idEquipo = idEquipo;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "idJugador=" + idJugador +
                ", nombre='" + nombre + '\'' +
                ", posicion='" + posicion + '\'' +
                ", dorsal=" + dorsal +
                ", idEquipo=" + idEquipo +
                '}';
    }
}
