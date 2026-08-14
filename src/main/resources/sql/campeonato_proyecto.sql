-- 1 campeonato
INSERT INTO campeonato (nombre, fecha_inicio, fecha_fin, sede, categoria) VALUES
('Torneo Primera Málaga', '2026-07-01', '2026-11-29', 'Málaga', 'Abierta');

-- 5 equipos (todos del Torneo Primera Málaga id=1)
INSERT INTO equipo (id_campeonato, nombre, ciudad, dt, colores, estadio) VALUES
(1, 'Calidosos',  'Málaga',     NULL, 'Rojo y Blanco',    'Estadio Municipal Málaga'),
(1, 'Fortaleza',  'Málaga',     NULL, 'Azul y Negro',     'Estadio Municipal Málaga'),
(1, 'Aliansa',    'Concepción', NULL, 'Verde y Blanco',   'Estadio Concepción'),
(1, 'Baterias',   'Molagavita', NULL, 'Amarillo y Negro', 'Estadio Molagavita'),
(1, 'Capitanejo', 'Capitanejo', NULL, 'Naranja y Blanco', 'Estadio Capitanejo');

-- 5 partidos programados (el torneo aún no ha iniciado)
-- Calidosos=1, Fortaleza=2, Aliansa=3, Baterias=4, Capitanejo=5
INSERT INTO partido (id_campeonato, id_equipo_local, id_equipo_visitante, fecha, hora, goles_local, goles_visitante, estado) VALUES
(1, 1, 2, '2026-07-05', '14:00:00', 0, 0, 'Programado'),
(1, 3, 4, '2026-07-05', '16:00:00', 0, 0, 'Programado'),
(1, 5, 1, '2026-07-12', '14:00:00', 0, 0, 'Programado'),
(1, 2, 3, '2026-07-12', '16:00:00', 0, 0, 'Programado'),
(1, 4, 5, '2026-07-19', '15:00:00', 0, 0, 'Programado');

-- 5 posiciones iniciales (todos en cero porque no ha iniciado)
INSERT INTO tabla_posiciones (id_campeonato, id_equipo, puntos, partidos_jugados, partidos_ganados, partidos_empatados, partidos_perdidos, goles_favor, goles_contra) VALUES
(1, 1, 0, 0, 0, 0, 0, 0, 0),
(1, 2, 0, 0, 0, 0, 0, 0, 0),
(1, 3, 0, 0, 0, 0, 0, 0, 0),
(1, 4, 0, 0, 0, 0, 0, 0, 0),
(1, 5, 0, 0, 0, 0, 0, 0, 0);

-- 5 árbitros del torneo
INSERT INTO arbitro (id_campeonato, nombre, rol, licencia) VALUES
(1, 'Roberto Cárdenas',  'Central',        'ARB-001'),
(1, 'Sofía Pineda',      'Asistente 1',    'ARB-002'),
(1, 'Miguel Ángel Cruz', 'Asistente 2',    'ARB-003'),
(1, 'Diana Morales',     'Cuarto árbitro', 'ARB-004'),
(1, 'Enrique Vásquez',   'Central',        'ARB-005');

-- 5 sugerencias
INSERT INTO sugerencia (id_campeonato, nombre_usuario, mensaje) VALUES
(1, 'Ana López',    'Sería genial transmitir los partidos en vivo por redes sociales.'),
(1, 'Carlos Vega',  'Solicito mejorar el sistema de venta de boletas en línea.'),
(1, 'Juan Pérez',   'Propongo que los partidos sean los domingos en la mañana.'),
(1, 'María Torres', 'Sería bueno tener zona de comidas en el estadio.'),
(1, 'Pedro Niño',   'Excelente iniciativa, éxitos al comité organizador.');

SELECT * FROM campeonato;
SELECT * FROM equipo;
SELECT * FROM partido;
SELECT * FROM tabla_posiciones;
SELECT * FROM arbitro;
SELECT * FROM sugerencia;
