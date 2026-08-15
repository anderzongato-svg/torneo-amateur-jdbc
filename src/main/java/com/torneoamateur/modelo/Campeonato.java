package com.torneoamateur.modelo;

import java.time.LocalDate;

/**
 * Modelo que representa un campeonato.
 * Corresponde a la tabla `campeonato` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Campeonato {

    private int idCampeonato;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String sede;
    private String categoria;

    public Campeonato() {
    }

    public Campeonato(String nombre, LocalDate fechaInicio, LocalDate fechaFin, String sede, String categoria) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.sede = sede;
        this.categoria = categoria;
    }

    public Campeonato(int idCampeonato, String nombre, LocalDate fechaInicio, LocalDate fechaFin,
                       String sede, String categoria) {
        this.idCampeonato = idCampeonato;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.sede = sede;
        this.categoria = categoria;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Campeonato{" +
                "idCampeonato=" + idCampeonato +
                ", nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", sede='" + sede + '\'' +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}
