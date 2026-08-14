package com.torneoamateur;

import com.torneoamateur.vista.MenuPrincipal;

/**
 * Punto de entrada de la aplicación Torneo Primera Málaga.
 * Delega el flujo al menú de consola (capa vista).
 *
 * Autor: Anderzon — SENA ADSO
 */
public class Main {

    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
    }
}
