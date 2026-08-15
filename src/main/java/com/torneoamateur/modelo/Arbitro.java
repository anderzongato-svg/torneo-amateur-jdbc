package com.torneoamateur.modelo;

/**
 * Modelo que representa un árbitro del campeonato.
 * Corresponde a la tabla `arbitro` de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Arbitro {

    private int idArbitro;
    private int idCampeonato;
    private String nombre;
    private String rol;
    private String licencia;

    public Arbitro() {
    }

    public Arbitro(int idCampeonato, String nombre, String rol, String licencia) {
        this.idCampeonato = idCampeonato;
        this.nombre = nombre;
        this.rol = rol;
        this.licencia = licencia;
    }

    public Arbitro(int idArbitro, int idCampeonato, String nombre, String rol, String licencia) {
        this.idArbitro = idArbitro;
        this.idCampeonato = idCampeonato;
        this.nombre = nombre;
        this.rol = rol;
        this.licencia = licencia;
    }

    public int getIdArbitro() {
        return idArbitro;
    }

    public void setIdArbitro(int idArbitro) {
        this.idArbitro = idArbitro;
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

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    @Override
    public String toString() {
        return "Arbitro{" +
                "idArbitro=" + idArbitro +
                ", idCampeonato=" + idCampeonato +
                ", nombre='" + nombre + '\'' +
                ", rol='" + rol + '\'' +
                ", licencia='" + licencia + '\'' +
                '}';
    }
}
