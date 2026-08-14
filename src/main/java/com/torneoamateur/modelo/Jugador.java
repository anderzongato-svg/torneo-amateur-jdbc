package com.torneoamateur.modelo;

import java.time.LocalDate;

/**
 * Modelo que representa un jugador.
 * Corresponde a la tabla `jugador` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Jugador {

    private int idJugador;
    private int idEquipo;
    private String nombre;
    private String posicion;
    private int numeroCamiseta;
    private LocalDate fechaNacimiento;

    public Jugador() {
    }

    /** Constructor para crear un jugador nuevo (sin id, aún no insertado). */
    public Jugador(int idEquipo, String nombre, String posicion, int numeroCamiseta, LocalDate fechaNacimiento) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.posicion = posicion;
        this.numeroCamiseta = numeroCamiseta;
        this.fechaNacimiento = fechaNacimiento;
    }

    /** Constructor completo, usado al leer un registro desde la base de datos. */
    public Jugador(int idJugador, int idEquipo, String nombre, String posicion,
                    int numeroCamiseta, LocalDate fechaNacimiento) {
        this.idJugador = idJugador;
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.posicion = posicion;
        this.numeroCamiseta = numeroCamiseta;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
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

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public int getNumeroCamiseta() {
        return numeroCamiseta;
    }

    public void setNumeroCamiseta(int numeroCamiseta) {
        this.numeroCamiseta = numeroCamiseta;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "idJugador=" + idJugador +
                ", idEquipo=" + idEquipo +
                ", nombre='" + nombre + '\'' +
                ", posicion='" + posicion + '\'' +
                ", numeroCamiseta=" + numeroCamiseta +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
}
