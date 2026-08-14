package com.torneoamateur.vista;

import com.torneoamateur.dao.EquipoDAO;
import com.torneoamateur.dao.JugadorDAO;
import com.torneoamateur.modelo.Equipo;
import com.torneoamateur.modelo.Jugador;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Capa de vista: menú de consola para probar las operaciones CRUD
 * de Equipos y Jugadores sobre la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class MenuPrincipal {

    private final Scanner teclado = new Scanner(System.in);
    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final JugadorDAO jugadorDAO = new JugadorDAO();

    /** Punto de entrada del menú: se repite hasta que el usuario elige salir. */
    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuEquipos();
                case 2 -> menuJugadores();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        teclado.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n===== TORNEO PRIMERA MÁLAGA =====");
        System.out.println("1. Gestionar Equipos");
        System.out.println("2. Gestionar Jugadores");
        System.out.println("0. Salir");
    }

    // ------------------------------------------------------------
    // GESTIÓN DE EQUIPOS
    // ------------------------------------------------------------

    private void menuEquipos() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Equipos ---");
            System.out.println("1. Insertar equipo");
            System.out.println("2. Listar equipos");
            System.out.println("3. Consultar equipo por id");
            System.out.println("4. Actualizar equipo");
            System.out.println("5. Eliminar equipo");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> insertarEquipo();
                case 2 -> listarEquipos();
                case 3 -> consultarEquipo();
                case 4 -> actualizarEquipo();
                case 5 -> eliminarEquipo();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarEquipo() {
        int idCampeonato = leerEntero("Id del campeonato: ");
        System.out.print("Nombre del equipo: ");
        String nombre = teclado.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = teclado.nextLine();
        System.out.print("Director técnico (Enter si no aplica): ");
        String dt = teclado.nextLine();
        System.out.print("Colores: ");
        String colores = teclado.nextLine();
        System.out.print("Estadio: ");
        String estadio = teclado.nextLine();

        Equipo equipo = new Equipo(idCampeonato, nombre, ciudad, dt.isBlank() ? null : dt, colores, estadio);
        boolean exito = equipoDAO.insertar(equipo);
        System.out.println(exito ? "Equipo insertado correctamente." : "No se pudo insertar el equipo.");
    }

    private void listarEquipos() {
        List<Equipo> equipos = equipoDAO.consultarTodos();
        if (equipos.isEmpty()) {
            System.out.println("No hay equipos registrados.");
            return;
        }
        for (Equipo equipo : equipos) {
            System.out.println(equipo);
        }
    }

    private void consultarEquipo() {
        int id = leerEntero("Id del equipo: ");
        Equipo equipo = equipoDAO.consultarPorId(id);
        System.out.println(equipo != null ? equipo : "No existe un equipo con ese id.");
    }

    private void actualizarEquipo() {
        int id = leerEntero("Id del equipo a actualizar: ");
        Equipo equipo = equipoDAO.consultarPorId(id);

        if (equipo == null) {
            System.out.println("No existe un equipo con ese id.");
            return;
        }

        System.out.print("Nuevo nombre (" + equipo.getNombre() + "): ");
        equipo.setNombre(teclado.nextLine());
        System.out.print("Nueva ciudad (" + equipo.getCiudad() + "): ");
        equipo.setCiudad(teclado.nextLine());
        System.out.print("Nuevo DT (" + equipo.getDt() + "): ");
        equipo.setDt(teclado.nextLine());
        System.out.print("Nuevos colores (" + equipo.getColores() + "): ");
        equipo.setColores(teclado.nextLine());
        System.out.print("Nuevo estadio (" + equipo.getEstadio() + "): ");
        equipo.setEstadio(teclado.nextLine());

        boolean exito = equipoDAO.actualizar(equipo);
        System.out.println(exito ? "Equipo actualizado correctamente." : "No se pudo actualizar el equipo.");
    }

    private void eliminarEquipo() {
        int id = leerEntero("Id del equipo a eliminar: ");
        boolean exito = equipoDAO.eliminar(id);
        System.out.println(exito ? "Equipo eliminado correctamente." : "No se pudo eliminar el equipo.");
    }

    // ------------------------------------------------------------
    // GESTIÓN DE JUGADORES
    // ------------------------------------------------------------

    private void menuJugadores() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Jugadores ---");
            System.out.println("1. Insertar jugador");
            System.out.println("2. Listar jugadores");
            System.out.println("3. Consultar jugador por id");
            System.out.println("4. Actualizar jugador");
            System.out.println("5. Eliminar jugador");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> insertarJugador();
                case 2 -> listarJugadores();
                case 3 -> consultarJugador();
                case 4 -> actualizarJugador();
                case 5 -> eliminarJugador();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarJugador() {
        int idEquipo = leerEntero("Id del equipo al que pertenece: ");
        System.out.print("Nombre del jugador: ");
        String nombre = teclado.nextLine();
        System.out.print("Posición (Portero, Defensa, Mediocampista, Delantero): ");
        String posicion = teclado.nextLine();
        int numeroCamiseta = leerEntero("Número de camiseta: ");
        LocalDate fechaNacimiento = leerFechaOpcional("Fecha de nacimiento (AAAA-MM-DD, Enter si no aplica): ");

        Jugador jugador = new Jugador(idEquipo, nombre, posicion, numeroCamiseta, fechaNacimiento);
        boolean exito = jugadorDAO.insertar(jugador);
        System.out.println(exito ? "Jugador insertado correctamente." : "No se pudo insertar el jugador.");
    }

    private void listarJugadores() {
        List<Jugador> jugadores = jugadorDAO.consultarTodos();
        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados.");
            return;
        }
        for (Jugador jugador : jugadores) {
            System.out.println(jugador);
        }
    }

    private void consultarJugador() {
        int id = leerEntero("Id del jugador: ");
        Jugador jugador = jugadorDAO.consultarPorId(id);
        System.out.println(jugador != null ? jugador : "No existe un jugador con ese id.");
    }

    private void actualizarJugador() {
        int id = leerEntero("Id del jugador a actualizar: ");
        Jugador jugador = jugadorDAO.consultarPorId(id);

        if (jugador == null) {
            System.out.println("No existe un jugador con ese id.");
            return;
        }

        System.out.print("Nuevo nombre (" + jugador.getNombre() + "): ");
        jugador.setNombre(teclado.nextLine());
        System.out.print("Nueva posición (" + jugador.getPosicion() + "): ");
        jugador.setPosicion(teclado.nextLine());
        jugador.setNumeroCamiseta(leerEntero("Nuevo número de camiseta: "));
        jugador.setIdEquipo(leerEntero("Nuevo id de equipo: "));
        jugador.setFechaNacimiento(
                leerFechaOpcional("Nueva fecha de nacimiento (AAAA-MM-DD, Enter para dejarla igual: "
                        + jugador.getFechaNacimiento() + "): "));

        boolean exito = jugadorDAO.actualizar(jugador);
        System.out.println(exito ? "Jugador actualizado correctamente." : "No se pudo actualizar el jugador.");
    }

    private void eliminarJugador() {
        int id = leerEntero("Id del jugador a eliminar: ");
        boolean exito = jugadorDAO.eliminar(id);
        System.out.println(exito ? "Jugador eliminado correctamente." : "No se pudo eliminar el jugador.");
    }

    // ------------------------------------------------------------
    // UTILIDAD
    // ------------------------------------------------------------

    /** Lee un entero de forma segura, repitiendo la pregunta si el dato no es válido. */
    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!teclado.hasNextInt()) {
            System.out.println("Por favor ingrese un número válido.");
            teclado.next();
            System.out.print(mensaje);
        }
        int valor = teclado.nextInt();
        teclado.nextLine(); // limpiar el salto de línea pendiente
        return valor;
    }

    /** Lee una fecha AAAA-MM-DD; devuelve null si el usuario deja el campo vacío. */
    private LocalDate leerFechaOpcional(String mensaje) {
        System.out.print(mensaje);
        String texto = teclado.nextLine();
        if (texto.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(texto.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha inválido, se guardará sin fecha de nacimiento.");
            return null;
        }
    }
}
