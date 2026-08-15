package com.torneoamateur.vista;

import com.torneoamateur.dao.ArbitroDAO;
import com.torneoamateur.dao.CampeonatoDAO;
import com.torneoamateur.dao.EquipoDAO;
import com.torneoamateur.dao.GoleadorDAO;
import com.torneoamateur.dao.JugadorDAO;
import com.torneoamateur.dao.PartidoDAO;
import com.torneoamateur.dao.SugerenciaDAO;
import com.torneoamateur.dao.TablaPosicionesDAO;
import com.torneoamateur.modelo.Arbitro;
import com.torneoamateur.modelo.Campeonato;
import com.torneoamateur.modelo.Equipo;
import com.torneoamateur.modelo.Goleador;
import com.torneoamateur.modelo.Jugador;
import com.torneoamateur.modelo.Partido;
import com.torneoamateur.modelo.Sugerencia;
import com.torneoamateur.modelo.TablaPosicion;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Capa de vista: menú de consola para probar las operaciones CRUD
 * de las 8 tablas de la base de datos campeonato_futbol.
 *
 * Autor: Anderzon — SENA ADSO
 */
public class MenuPrincipal {

    private final Scanner teclado = new Scanner(System.in);

    private final CampeonatoDAO campeonatoDAO = new CampeonatoDAO();
    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final JugadorDAO jugadorDAO = new JugadorDAO();
    private final PartidoDAO partidoDAO = new PartidoDAO();
    private final TablaPosicionesDAO tablaPosicionesDAO = new TablaPosicionesDAO();
    private final GoleadorDAO goleadorDAO = new GoleadorDAO();
    private final ArbitroDAO arbitroDAO = new ArbitroDAO();
    private final SugerenciaDAO sugerenciaDAO = new SugerenciaDAO();

    /** Punto de entrada del menú: se repite hasta que el usuario elige salir. */
    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuCampeonatos();
                case 2 -> menuEquipos();
                case 3 -> menuJugadores();
                case 4 -> menuPartidos();
                case 5 -> menuTablaPosiciones();
                case 6 -> menuGoleadores();
                case 7 -> menuArbitros();
                case 8 -> menuSugerencias();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        teclado.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n===== TORNEO PRIMERA MÁLAGA =====");
        System.out.println("1. Gestionar Campeonatos");
        System.out.println("2. Gestionar Equipos");
        System.out.println("3. Gestionar Jugadores");
        System.out.println("4. Gestionar Partidos");
        System.out.println("5. Gestionar Tabla de Posiciones");
        System.out.println("6. Gestionar Goleadores");
        System.out.println("7. Gestionar Árbitros");
        System.out.println("8. Gestionar Sugerencias");
        System.out.println("0. Salir");
    }

    // ------------------------------------------------------------
    // CAMPEONATOS
    // ------------------------------------------------------------

    private void menuCampeonatos() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Campeonatos");
            switch (opcion) {
                case 1 -> insertarCampeonato();
                case 2 -> listar(campeonatoDAO.consultarTodos());
                case 3 -> consultarPorId("Id del campeonato: ", campeonatoDAO::consultarPorId);
                case 4 -> actualizarCampeonato();
                case 5 -> eliminarPorId("Id del campeonato a eliminar: ", campeonatoDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarCampeonato() {
        System.out.print("Nombre del campeonato: ");
        String nombre = teclado.nextLine();
        LocalDate fechaInicio = leerFecha("Fecha de inicio (AAAA-MM-DD): ");
        LocalDate fechaFin = leerFecha("Fecha de fin (AAAA-MM-DD): ");
        System.out.print("Sede: ");
        String sede = teclado.nextLine();
        System.out.print("Categoría: ");
        String categoria = teclado.nextLine();

        Campeonato campeonato = new Campeonato(nombre, fechaInicio, fechaFin, sede, categoria);
        informar(campeonatoDAO.insertar(campeonato), "campeonato");
    }

    private void actualizarCampeonato() {
        int id = leerEntero("Id del campeonato a actualizar: ");
        Campeonato campeonato = campeonatoDAO.consultarPorId(id);
        if (campeonato == null) {
            System.out.println("No existe un campeonato con ese id.");
            return;
        }
        System.out.print("Nuevo nombre (" + campeonato.getNombre() + "): ");
        campeonato.setNombre(teclado.nextLine());
        campeonato.setFechaInicio(leerFecha("Nueva fecha de inicio (AAAA-MM-DD): "));
        campeonato.setFechaFin(leerFecha("Nueva fecha de fin (AAAA-MM-DD): "));
        System.out.print("Nueva sede (" + campeonato.getSede() + "): ");
        campeonato.setSede(teclado.nextLine());
        System.out.print("Nueva categoría (" + campeonato.getCategoria() + "): ");
        campeonato.setCategoria(teclado.nextLine());

        informar(campeonatoDAO.actualizar(campeonato), "campeonato");
    }

    // ------------------------------------------------------------
    // EQUIPOS
    // ------------------------------------------------------------

    private void menuEquipos() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Equipos");
            switch (opcion) {
                case 1 -> insertarEquipo();
                case 2 -> listar(equipoDAO.consultarTodos());
                case 3 -> consultarPorId("Id del equipo: ", equipoDAO::consultarPorId);
                case 4 -> actualizarEquipo();
                case 5 -> eliminarPorId("Id del equipo a eliminar: ", equipoDAO::eliminar);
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
        informar(equipoDAO.insertar(equipo), "equipo");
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

        informar(equipoDAO.actualizar(equipo), "equipo");
    }

    // ------------------------------------------------------------
    // JUGADORES
    // ------------------------------------------------------------

    private void menuJugadores() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Jugadores");
            switch (opcion) {
                case 1 -> insertarJugador();
                case 2 -> listar(jugadorDAO.consultarTodos());
                case 3 -> consultarPorId("Id del jugador: ", jugadorDAO::consultarPorId);
                case 4 -> actualizarJugador();
                case 5 -> eliminarPorId("Id del jugador a eliminar: ", jugadorDAO::eliminar);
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
        informar(jugadorDAO.insertar(jugador), "jugador");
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

        informar(jugadorDAO.actualizar(jugador), "jugador");
    }

    // ------------------------------------------------------------
    // PARTIDOS
    // ------------------------------------------------------------

    private void menuPartidos() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Partidos");
            switch (opcion) {
                case 1 -> insertarPartido();
                case 2 -> listar(partidoDAO.consultarTodos());
                case 3 -> consultarPorId("Id del partido: ", partidoDAO::consultarPorId);
                case 4 -> actualizarPartido();
                case 5 -> eliminarPorId("Id del partido a eliminar: ", partidoDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarPartido() {
        int idCampeonato = leerEntero("Id del campeonato: ");
        int idEquipoLocal = leerEntero("Id del equipo local: ");
        int idEquipoVisitante = leerEntero("Id del equipo visitante: ");
        LocalDate fecha = leerFecha("Fecha (AAAA-MM-DD): ");
        LocalTime hora = leerHora("Hora (HH:MM): ");

        Partido partido = new Partido(idCampeonato, idEquipoLocal, idEquipoVisitante, fecha, hora);
        informar(partidoDAO.insertar(partido), "partido");
    }

    private void actualizarPartido() {
        int id = leerEntero("Id del partido a actualizar: ");
        Partido partido = partidoDAO.consultarPorId(id);
        if (partido == null) {
            System.out.println("No existe un partido con ese id.");
            return;
        }
        partido.setFecha(leerFecha("Nueva fecha (AAAA-MM-DD): "));
        partido.setHora(leerHora("Nueva hora (HH:MM): "));
        partido.setGolesLocal(leerEntero("Goles del equipo local: "));
        partido.setGolesVisitante(leerEntero("Goles del equipo visitante: "));
        System.out.print("Nuevo estado (Programado, Jugado, Suspendido) [" + partido.getEstado() + "]: ");
        String estado = teclado.nextLine();
        if (!estado.isBlank()) {
            partido.setEstado(estado);
        }

        informar(partidoDAO.actualizar(partido), "partido");
    }

    // ------------------------------------------------------------
    // TABLA DE POSICIONES
    // ------------------------------------------------------------

    private void menuTablaPosiciones() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Tabla de Posiciones");
            switch (opcion) {
                case 1 -> insertarPosicion();
                case 2 -> listar(tablaPosicionesDAO.consultarTodos());
                case 3 -> consultarPorId("Id de la posición: ", tablaPosicionesDAO::consultarPorId);
                case 4 -> actualizarPosicion();
                case 5 -> eliminarPorId("Id de la posición a eliminar: ", tablaPosicionesDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarPosicion() {
        int idCampeonato = leerEntero("Id del campeonato: ");
        int idEquipo = leerEntero("Id del equipo: ");
        int puntos = leerEntero("Puntos: ");
        int jugados = leerEntero("Partidos jugados: ");
        int ganados = leerEntero("Partidos ganados: ");
        int empatados = leerEntero("Partidos empatados: ");
        int perdidos = leerEntero("Partidos perdidos: ");
        int golesFavor = leerEntero("Goles a favor: ");
        int golesContra = leerEntero("Goles en contra: ");

        TablaPosicion posicion = new TablaPosicion(idCampeonato, idEquipo, puntos, jugados, ganados,
                empatados, perdidos, golesFavor, golesContra);
        informar(tablaPosicionesDAO.insertar(posicion), "registro de posición");
    }

    private void actualizarPosicion() {
        int id = leerEntero("Id de la posición a actualizar: ");
        TablaPosicion posicion = tablaPosicionesDAO.consultarPorId(id);
        if (posicion == null) {
            System.out.println("No existe un registro de posición con ese id.");
            return;
        }
        posicion.setPuntos(leerEntero("Nuevos puntos: "));
        posicion.setPartidosJugados(leerEntero("Nuevos partidos jugados: "));
        posicion.setPartidosGanados(leerEntero("Nuevos partidos ganados: "));
        posicion.setPartidosEmpatados(leerEntero("Nuevos partidos empatados: "));
        posicion.setPartidosPerdidos(leerEntero("Nuevos partidos perdidos: "));
        posicion.setGolesFavor(leerEntero("Nuevos goles a favor: "));
        posicion.setGolesContra(leerEntero("Nuevos goles en contra: "));

        informar(tablaPosicionesDAO.actualizar(posicion), "registro de posición");
    }

    // ------------------------------------------------------------
    // GOLEADORES
    // ------------------------------------------------------------

    private void menuGoleadores() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Goleadores");
            switch (opcion) {
                case 1 -> insertarGoleador();
                case 2 -> listar(goleadorDAO.consultarTodos());
                case 3 -> consultarPorId("Id del registro de gol: ", goleadorDAO::consultarPorId);
                case 4 -> actualizarGoleador();
                case 5 -> eliminarPorId("Id del registro a eliminar: ", goleadorDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarGoleador() {
        int idJugador = leerEntero("Id del jugador: ");
        int idPartido = leerEntero("Id del partido: ");
        int goles = leerEntero("Cantidad de goles: ");

        Goleador goleador = new Goleador(idJugador, idPartido, goles);
        informar(goleadorDAO.insertar(goleador), "registro de gol");
    }

    private void actualizarGoleador() {
        int id = leerEntero("Id del registro a actualizar: ");
        Goleador goleador = goleadorDAO.consultarPorId(id);
        if (goleador == null) {
            System.out.println("No existe un registro con ese id.");
            return;
        }
        goleador.setIdJugador(leerEntero("Nuevo id de jugador: "));
        goleador.setIdPartido(leerEntero("Nuevo id de partido: "));
        goleador.setGoles(leerEntero("Nueva cantidad de goles: "));

        informar(goleadorDAO.actualizar(goleador), "registro de gol");
    }

    // ------------------------------------------------------------
    // ÁRBITROS
    // ------------------------------------------------------------

    private void menuArbitros() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Árbitros");
            switch (opcion) {
                case 1 -> insertarArbitro();
                case 2 -> listar(arbitroDAO.consultarTodos());
                case 3 -> consultarPorId("Id del árbitro: ", arbitroDAO::consultarPorId);
                case 4 -> actualizarArbitro();
                case 5 -> eliminarPorId("Id del árbitro a eliminar: ", arbitroDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarArbitro() {
        int idCampeonato = leerEntero("Id del campeonato: ");
        System.out.print("Nombre del árbitro: ");
        String nombre = teclado.nextLine();
        System.out.print("Rol (Central, Asistente, Cuarto árbitro): ");
        String rol = teclado.nextLine();
        System.out.print("Licencia: ");
        String licencia = teclado.nextLine();

        Arbitro arbitro = new Arbitro(idCampeonato, nombre, rol, licencia);
        informar(arbitroDAO.insertar(arbitro), "árbitro");
    }

    private void actualizarArbitro() {
        int id = leerEntero("Id del árbitro a actualizar: ");
        Arbitro arbitro = arbitroDAO.consultarPorId(id);
        if (arbitro == null) {
            System.out.println("No existe un árbitro con ese id.");
            return;
        }
        System.out.print("Nuevo nombre (" + arbitro.getNombre() + "): ");
        arbitro.setNombre(teclado.nextLine());
        System.out.print("Nuevo rol (" + arbitro.getRol() + "): ");
        arbitro.setRol(teclado.nextLine());
        System.out.print("Nueva licencia (" + arbitro.getLicencia() + "): ");
        arbitro.setLicencia(teclado.nextLine());

        informar(arbitroDAO.actualizar(arbitro), "árbitro");
    }

    // ------------------------------------------------------------
    // SUGERENCIAS
    // ------------------------------------------------------------

    private void menuSugerencias() {
        int opcion;
        do {
            opcion = mostrarSubmenu("Sugerencias");
            switch (opcion) {
                case 1 -> insertarSugerencia();
                case 2 -> listar(sugerenciaDAO.consultarTodos());
                case 3 -> consultarPorId("Id de la sugerencia: ", sugerenciaDAO::consultarPorId);
                case 4 -> actualizarSugerencia();
                case 5 -> eliminarPorId("Id de la sugerencia a eliminar: ", sugerenciaDAO::eliminar);
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void insertarSugerencia() {
        int idCampeonato = leerEntero("Id del campeonato: ");
        System.out.print("Nombre de usuario: ");
        String nombreUsuario = teclado.nextLine();
        System.out.print("Mensaje: ");
        String mensaje = teclado.nextLine();

        Sugerencia sugerencia = new Sugerencia(idCampeonato, nombreUsuario, mensaje);
        informar(sugerenciaDAO.insertar(sugerencia), "sugerencia");
    }

    private void actualizarSugerencia() {
        int id = leerEntero("Id de la sugerencia a actualizar: ");
        Sugerencia sugerencia = sugerenciaDAO.consultarPorId(id);
        if (sugerencia == null) {
            System.out.println("No existe una sugerencia con ese id.");
            return;
        }
        System.out.print("Nuevo nombre de usuario (" + sugerencia.getNombreUsuario() + "): ");
        sugerencia.setNombreUsuario(teclado.nextLine());
        System.out.print("Nuevo mensaje (" + sugerencia.getMensaje() + "): ");
        sugerencia.setMensaje(teclado.nextLine());

        informar(sugerenciaDAO.actualizar(sugerencia), "sugerencia");
    }

    // ------------------------------------------------------------
    // UTILIDADES GENERALES
    // ------------------------------------------------------------

    private int mostrarSubmenu(String entidad) {
        System.out.println("\n--- Gestión de " + entidad + " ---");
        System.out.println("1. Insertar");
        System.out.println("2. Listar todos");
        System.out.println("3. Consultar por id");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.println("0. Volver");
        return leerEntero("Seleccione una opción: ");
    }

    private <T> void listar(List<T> elementos) {
        if (elementos.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }
        elementos.forEach(System.out::println);
    }

    private <T> void consultarPorId(String mensaje, java.util.function.IntFunction<T> consulta) {
        int id = leerEntero(mensaje);
        T resultado = consulta.apply(id);
        System.out.println(resultado != null ? resultado : "No existe un registro con ese id.");
    }

    private void eliminarPorId(String mensaje, java.util.function.IntPredicate eliminar) {
        int id = leerEntero(mensaje);
        informar(eliminar.test(id), "registro");
    }

    private void informar(boolean exito, String entidad) {
        System.out.println(exito
                ? "Operación sobre " + entidad + " realizada correctamente."
                : "No se pudo completar la operación sobre " + entidad + ".");
    }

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

    /** Lee una fecha AAAA-MM-DD, repitiendo la pregunta hasta que el formato sea válido. */
    private LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(teclado.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use AAAA-MM-DD.");
            }
        }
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
            System.out.println("Formato de fecha inválido, se guardará sin fecha.");
            return null;
        }
    }

    /** Lee una hora HH:MM, repitiendo la pregunta hasta que el formato sea válido. */
    private LocalTime leerHora(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalTime.parse(teclado.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use HH:MM (ej. 15:00).");
            }
        }
    }
}
