package com.torneoamateur.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Modelo que representa un partido.
 * Corresponde a la tabla `partido` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Partido {

    private int idPartido;
    private int idCampeonato;
    private int idEquipoLocal;
    private int idEquipoVisitante;
    private LocalDate fecha;
    private LocalTime hora;
    private int golesLocal;
    private int golesVisitante;
    private String estado;

    public Partido() {
    }

    public Partido(int idCampeonato, int idEquipoLocal, int idEquipoVisitante, LocalDate fecha, LocalTime hora) {
        this.idCampeonato = idCampeonato;
        this.idEquipoLocal = idEquipoLocal;
        this.idEquipoVisitante = idEquipoVisitante;
        this.fecha = fecha;
        this.hora = hora;
        this.golesLocal = 0;
        this.golesVisitante = 0;
        this.estado = "Programado";
    }

    public Partido(int idPartido, int idCampeonato, int idEquipoLocal, int idEquipoVisitante,
                    LocalDate fecha, LocalTime hora, int golesLocal, int golesVisitante, String estado) {
        this.idPartido = idPartido;
        this.idCampeonato = idCampeonato;
        this.idEquipoLocal = idEquipoLocal;
        this.idEquipoVisitante = idEquipoVisitante;
        this.fecha = fecha;
        this.hora = hora;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
        this.estado = estado;
    }

    public int getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(int idPartido) {
        this.idPartido = idPartido;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public int getIdEquipoLocal() {
        return idEquipoLocal;
    }

    public void setIdEquipoLocal(int idEquipoLocal) {
        this.idEquipoLocal = idEquipoLocal;
    }

    public int getIdEquipoVisitante() {
        return idEquipoVisitante;
    }

    public void setIdEquipoVisitante(int idEquipoVisitante) {
        this.idEquipoVisitante = idEquipoVisitante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Partido{" +
                "idPartido=" + idPartido +
                ", idCampeonato=" + idCampeonato +
                ", idEquipoLocal=" + idEquipoLocal +
                ", idEquipoVisitante=" + idEquipoVisitante +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", golesLocal=" + golesLocal +
                ", golesVisitante=" + golesVisitante +
                ", estado='" + estado + '\'' +
                '}';
    }
}
