package com.torneoamateur.modelo;

/**
 * Modelo que representa un equipo del campeonato.
 * Corresponde a la tabla `equipo` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Equipo {

    private int idEquipo;
    private int idCampeonato;
    private String nombre;
    private String ciudad;
    private String dt;
    private String colores;
    private String estadio;

    public Equipo() {
    }

    /** Constructor para crear un equipo nuevo (sin id, aún no insertado). */
    public Equipo(int idCampeonato, String nombre, String ciudad, String dt, String colores, String estadio) {
        this.idCampeonato = idCampeonato;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.dt = dt;
        this.colores = colores;
        this.estadio = estadio;
    }

    /** Constructor completo, usado al leer un registro desde la base de datos. */
    public Equipo(int idEquipo, int idCampeonato, String nombre, String ciudad, String dt,
                  String colores, String estadio) {
        this.idEquipo = idEquipo;
        this.idCampeonato = idCampeonato;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.dt = dt;
        this.colores = colores;
        this.estadio = estadio;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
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

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDt() {
        return dt;
    }

    public void setDt(String dt) {
        this.dt = dt;
    }

    public String getColores() {
        return colores;
    }

    public void setColores(String colores) {
        this.colores = colores;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "idEquipo=" + idEquipo +
                ", idCampeonato=" + idCampeonato +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", dt='" + dt + '\'' +
                ", colores='" + colores + '\'' +
                ", estadio='" + estadio + '\'' +
                '}';
    }
}
