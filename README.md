# Torneo Primera Málaga — Módulo de Codificación (JDBC)

Proyecto Java + JDBC que implementa el acceso a datos del **Torneo Primera Málaga**
sobre la base de datos MySQL `campeonato_futbol`.

## Trazabilidad con artefactos previos

Este módulo de codificación es la continuación directa de los artefactos del
ciclo de software desarrollados con anterioridad para el mismo proyecto:

- **Diseño de base de datos**: las clases `Equipo` y `Jugador`, y las
  consultas SQL de `EquipoDAO`/`JugadorDAO`, están alineadas exactamente con
  el script de creación de base de datos (`paso1_craciondebase.sql`) del
  modelo entidad-relación construido en la fase de diseño (MySQL Workbench):
  tablas `campeonato`, `equipo`, `jugador`, `partido`, `tabla_posiciones`,
  `goleador`, `arbitro` y `sugerencia`.
- **Historias de usuario / casos de uso**: las operaciones CRUD de este módulo
  (insertar, listar, consultar, actualizar y eliminar equipos y jugadores)
  cubren los casos de uso de administración de equipos y jugadores definidos
  en el análisis del sistema.
- **Prototipo / front-end (`login/`)**: el dashboard HTML/CSS/JS ya entregado
  (evidencia GA6-220501096-AA4-EV03) maneja los mismos conceptos de equipos y
  jugadores que ahora persisten en la base de datos real a través de este
  módulo.

## Esquema real utilizado (base `campeonato_futbol`)

```
equipo   : id_equipo, id_campeonato, nombre, ciudad, dt, colores, estadio
jugador  : id_jugador, id_equipo, nombre, posicion, numero_camiseta, fecha_nacimiento
```

Las estadísticas de partidos/goles de cada equipo **no** viven en la tabla
`equipo`: se calculan y guardan en `tabla_posiciones`, una tabla aparte
vinculada a `equipo` y `campeonato`. Este módulo cubre el CRUD de `equipo` y
`jugador`; las tablas `campeonato`, `partido`, `tabla_posiciones`, `goleador`,
`arbitro` y `sugerencia` existen en la base pero aún no tienen su propio DAO —
se pueden agregar siguiendo el mismo patrón si el alcance del trabajo lo pide.

## Arquitectura por capas

```
com.torneoamateur
 ├── Main.java              → punto de entrada de la aplicación
 ├── conexion/
 │    └── ConexionBD.java   → apertura de la conexión JDBC a MySQL (campeonato_futbol)
 ├── modelo/
 │    ├── Equipo.java       → POJO de la tabla equipo
 │    └── Jugador.java      → POJO de la tabla jugador
 ├── dao/
 │    ├── EquipoDAO.java    → CRUD de equipo (insertar, consultar, actualizar, eliminar)
 │    └── JugadorDAO.java   → CRUD de jugador (insertar, consultar, actualizar, eliminar)
 └── vista/
      └── MenuPrincipal.java → menú de consola para probar el CRUD
```

## Estándares de codificación aplicados

- **Clases**: PascalCase y sustantivos (`Equipo`, `Jugador`, `EquipoDAO`, `JugadorDAO`, `ConexionBD`, `MenuPrincipal`).
- **Métodos**: camelCase, verbo + complemento (`insertar`, `consultarTodos`, `consultarPorId`, `actualizar`, `eliminar`).
- **Variables**: camelCase, descriptivas (`idEquipo`, `numeroCamiseta`, `filasAfectadas`).
- **Paquetes**: minúsculas, un paquete por responsabilidad (`conexion`, `modelo`, `dao`, `vista`).

## Cómo ejecutar

1. Crear la base con los scripts de `Base de Datos/APP-Campeonato/`:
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
2. Commits separados por capa (config, conexión, modelo, dao, vista), más un
   commit de ajuste cuando se confirmó el esquema real de la base de datos.
3. Recomendado a partir de aquí: crear un repositorio remoto (GitHub) y usar
   ramas por funcionalidad (`feature/crud-equipos`, `feature/crud-jugadores`)
   antes de fusionar a `main`.
