-- Tabla para almacenar las salas disponibles
CREATE TABLE salas (
    id_sala SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    capacidad INT NOT NULL,
    activa BOOLEAN DEFAULT TRUE -- TRUE si está disponible, FALSE si está fuera de servicio
);

-- Tabla para almacenar las reservas
CREATE TABLE reservas (
    id_reserva VARCHAR(50) PRIMARY KEY,
    id_sala INT NOT NULL,
    organizador VARCHAR(100) NOT NULL,
    fecha DATE NOT NULL,
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL,
    CONSTRAINT fk_sala
        FOREIGN KEY(id_sala) 
        REFERENCES salas(id_sala)
);

-- Índices para mejorar el rendimiento de las búsquedas
CREATE INDEX idx_reservas_fecha ON reservas(fecha);
CREATE INDEX idx_reservas_sala_fecha ON reservas(id_sala, fecha);

-- Insertar algunas salas de ejemplo
INSERT INTO salas (nombre, capacidad, activa) VALUES
('Sala de Juntas A', 10, TRUE),
('Sala Creativa B', 8, TRUE),
('Auditorio Principal', 50, TRUE),
('Sala de Mantenimiento', 12, FALSE);
