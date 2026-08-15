# Torneo Primera Málaga — Módulo de Codificación (JDBC)

Proyecto Java + JDBC que implementa el acceso a datos completo del
**Torneo Primera Málaga** sobre la base de datos MySQL `campeonato_futbol`.

## Trazabilidad con artefactos previos

Este módulo de codificación es la continuación directa de los artefactos del
ciclo de software desarrollados con anterioridad para el mismo proyecto:

- **Diseño de base de datos**: las 8 clases modelo y sus DAO están alineados
  exactamente con el script de creación de base de datos
  (`paso1_craciondebase.sql`) del modelo entidad-relación construido en la
  fase de diseño (MySQL Workbench).
- **Historias de usuario / casos de uso**: las operaciones CRUD de este
  módulo cubren los casos de uso de administración de campeonatos, equipos,
  jugadores, partidos, tabla de posiciones, goleadores, árbitros y
  sugerencias definidos en el análisis del sistema.
- **Prototipo / front-end (`login/`)**: el dashboard HTML/CSS/JS ya entregado
  (evidencia GA6-220501096-AA4-EV03) maneja los mismos conceptos de equipos y
  jugadores que ahora persisten en la base de datos real a través de este
  módulo.

## Esquema de la base de datos (`campeonato_futbol`)

```
campeonato       : id_campeonato, nombre, fecha_inicio, fecha_fin, sede, categoria
equipo           : id_equipo, id_campeonato, nombre, ciudad, dt, colores, estadio
jugador          : id_jugador, id_equipo, nombre, posicion, numero_camiseta, fecha_nacimiento
partido          : id_partido, id_campeonato, id_equipo_local, id_equipo_visitante, fecha, hora, goles_local, goles_visitante, estado
tabla_posiciones : id_posicion, id_campeonato, id_equipo, puntos, partidos_jugados, partidos_ganados, partidos_empatados, partidos_perdidos, goles_favor, goles_contra
goleador         : id_goleador, id_jugador, id_partido, goles
arbitro          : id_arbitro, id_campeonato, nombre, rol, licencia
sugerencia       : id_sugerencia, id_campeonato, nombre_usuario, mensaje, fecha_envio
```

## Arquitectura por capas

```
com.torneoamateur
 ├── Main.java              → punto de entrada de la aplicación
 ├── conexion/
 │    └── ConexionBD.java   → apertura de la conexión JDBC a MySQL (campeonato_futbol)
 ├── modelo/                → un POJO por tabla (8 clases)
 │    ├── Campeonato.java
 │    ├── Equipo.java
 │    ├── Jugador.java
 │    ├── Partido.java
 │    ├── TablaPosicion.java
 │    ├── Goleador.java
 │    ├── Arbitro.java
 │    └── Sugerencia.java
 ├── dao/                   → un DAO con CRUD completo por tabla (8 clases)
 │    ├── CampeonatoDAO.java
 │    ├── EquipoDAO.java
 │    ├── JugadorDAO.java
 │    ├── PartidoDAO.java
 │    ├── TablaPosicionesDAO.java
 │    ├── GoleadorDAO.java
 │    ├── ArbitroDAO.java
 │    └── SugerenciaDAO.java
 └── vista/
      └── MenuPrincipal.java → menú de consola con submenú CRUD para cada una de las 8 entidades
```

Cada DAO implementa las mismas cuatro operaciones (`insertar`, `consultarTodos`
/ `consultarPorId`, `actualizar`, `eliminar`), usando `PreparedStatement` para
evitar inyección SQL y manejo de excepciones con mensajes claros.

## Estándares de codificación aplicados

- **Clases**: PascalCase y sustantivos (`Equipo`, `PartidoDAO`, `MenuPrincipal`, etc.).
- **Métodos**: camelCase, verbo + complemento (`insertar`, `consultarTodos`, `consultarPorId`, `actualizar`, `eliminar`).
- **Variables**: camelCase, descriptivas (`idEquipo`, `numeroCamiseta`, `filasAfectadas`).
- **Paquetes**: minúsculas, un paquete por responsabilidad (`conexion`, `modelo`, `dao`, `vista`).

## Cómo ejecutar

1. Crear la base con los scripts de `src/main/resources/sql/`:
   `paso1_craciondebase.sql` (estructura) y `campeonato_proyecto.sql` (datos de ejemplo).
2. Verificar que el usuario `torneo_app` (definido en `ConexionBD.java`) tenga
   permisos sobre la base `campeonato_futbol`.
3. Compilar y ejecutar con Maven:
   ```
   mvn compile
   mvn exec:java -Dexec.mainClass="com.torneoamateur.Main"
   ```

## Flujo de trabajo Git

1. `git init` — se creó el repositorio local para este módulo.
2. Commits separados por capa (config, conexión, modelo, dao, vista), un
   commit de ajuste cuando se confirmó el esquema real de la base de datos,
   y un commit final ampliando el CRUD a las 8 tablas del sistema.
3. Recomendado a partir de aquí: crear un repositorio remoto (GitHub) y usar
   ramas por funcionalidad antes de fusionar a `main`.
