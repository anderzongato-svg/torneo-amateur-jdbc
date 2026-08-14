# Torneo Primera Málaga — Módulo de Codificación (JDBC)

Proyecto Java + JDBC que implementa el acceso a datos del **Torneo Primera Málaga**
sobre la base de datos MySQL `resultados_deportivos`.

## Trazabilidad con artefactos previos

Este módulo de codificación es la continuación directa de los artefactos del
ciclo de software desarrollados con anterioridad para el mismo proyecto:

- **Diseño de base de datos**: el modelo `Equipo` y `Jugador`, y las tablas
  `equipos` y `jugadores` consultadas por los DAO, corresponden al modelo
  entidad-relación (MySQL Workbench) construido en la fase de diseño de base
  de datos.
- **Historias de usuario / casos de uso**: las operaciones CRUD de este módulo
  (insertar, listar, consultar, actualizar y eliminar equipos y jugadores)
  cubren los casos de uso de administración de equipos y jugadores definidos
  en el análisis del sistema.
- **Prototipo / front-end (`login/`)**: los campos manejados en el modelo
  (nombre, grupo, año de fundación, posición, dorsal, estadísticas de
  partidos y goles) son los mismos que se muestran en el dashboard HTML/CSS/JS
  ya entregado (evidencia GA6-220501096-AA4-EV03), manteniendo consistencia
  entre lo prototipado y lo codificado.

> ⚠️ **Nota importante sobre el esquema:** los nombres de columnas usados en
> los DAO (`id_equipo`, `anio_fundacion`, `partidos_jugados`, `goles_favor`,
> `id_jugador`, `posicion`, `dorsal`, `id_equipo`, etc.) son los que se
> asumieron a partir del modelo de datos y del prototipo del dashboard. Si tu
> script SQL real de creación de las tablas `equipos` y `jugadores` usa otros
> nombres de columna, ajusta las consultas en `EquipoDAO` y `JugadorDAO` para
> que coincidan exactamente con tu base de datos.

## Arquitectura por capas

```
com.torneoamateur
 ├── Main.java              → punto de entrada de la aplicación
 ├── conexion/
 │    └── ConexionBD.java   → apertura de la conexión JDBC a MySQL
 ├── modelo/
 │    ├── Equipo.java       → POJO de la tabla equipos
 │    └── Jugador.java      → POJO de la tabla jugadores
 ├── dao/
 │    ├── EquipoDAO.java    → CRUD de equipos (insertar, consultar, actualizar, eliminar)
 │    └── JugadorDAO.java   → CRUD de jugadores (insertar, consultar, actualizar, eliminar)
 └── vista/
      └── MenuPrincipal.java → menú de consola para probar el CRUD
```

## Estándares de codificación aplicados

- **Clases**: PascalCase y sustantivos (`Equipo`, `Jugador`, `EquipoDAO`, `JugadorDAO`, `ConexionBD`, `MenuPrincipal`).
- **Métodos**: camelCase, verbo + complemento (`insertar`, `consultarTodos`, `consultarPorId`, `actualizar`, `eliminar`).
- **Variables**: camelCase, descriptivas (`idEquipo`, `anioFundacion`, `filasAfectadas`).
- **Paquetes**: minúsculas, un paquete por responsabilidad (`conexion`, `modelo`, `dao`, `vista`).

## Cómo ejecutar

1. Asegúrate de tener MySQL corriendo con la base `resultados_deportivos` y el
   usuario `torneo_app` (definidos en `ConexionBD.java`).
2. Compila y ejecuta con Maven:
   ```
   mvn compile
   mvn exec:java -Dexec.mainClass="com.torneoamateur.Main"
   ```

## Flujo de trabajo Git

1. `git init` — se creó el repositorio local para este módulo.
2. `git add .` / `git commit` — commits con mensajes descriptivos por capa
   (conexión, modelo, DAO, vista).
3. Recomendado a partir de aquí: crear un repositorio remoto (GitHub) y usar
   ramas por funcionalidad (`feature/crud-equipos`, `feature/crud-jugadores`)
   antes de fusionar a `main`.
