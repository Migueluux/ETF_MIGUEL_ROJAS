CREATE DATABASE IF NOT EXISTS motorsur;
USE motorsur;

CREATE TABLE IF NOT EXISTS propietario (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE IF NOT EXISTS vehiculo (
    patente VARCHAR(6) PRIMARY KEY,
    rut_propietario VARCHAR(12) NOT NULL,
    tipo VARCHAR(15) NOT NULL, -- 'AUTO', 'MOTOCICLETA' o 'CAMION'
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio_fabricacion INT NOT NULL,
    kilometraje INT NOT NULL,
    estado VARCHAR(20) NOT NULL, -- 'Recibido', 'En reparación', 'Listo', 'Entregado'
    CONSTRAINT fk_vehiculo_propietario FOREIGN KEY (rut_propietario)
        REFERENCES propietario(rut) ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS auto (
    patente VARCHAR(6) PRIMARY KEY,
    cantidad_puertas INT NOT NULL,
    combustible VARCHAR(15) NOT NULL, -- 'bencina', 'diésel', 'eléctrico'
    CONSTRAINT fk_auto_vehiculo FOREIGN KEY (patente)
        REFERENCES vehiculo(patente) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS motocicleta (
    patente VARCHAR(6) PRIMARY KEY,
    cilindrada INT NOT NULL,
    tipo_uso VARCHAR(20) NOT NULL, -- 'urbana', 'deportiva', 'todoterreno'
    CONSTRAINT fk_moto_vehiculo FOREIGN KEY (patente)
        REFERENCES vehiculo(patente) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS camion (
    patente VARCHAR(6) PRIMARY KEY,
    capacidad_carga DOUBLE NOT NULL,
    cantidad_ejes INT NOT NULL,
    CONSTRAINT fk_camion_vehiculo FOREIGN KEY (patente)
        REFERENCES vehiculo(patente) ON DELETE CASCADE
);

-- Datos de prueba iniciales
INSERT IGNORE INTO propietario (rut, nombre_completo, telefono) VALUES
('12345678-9', 'Camila Soto', '987654321'),
('98765432-1', 'Diego Morales', '912345678');

INSERT IGNORE INTO vehiculo (patente, rut_propietario, tipo, marca, modelo, anio_fabricacion, kilometraje, estado) VALUES
('BCDF12', '12345678-9', 'AUTO', 'Toyota', 'Corolla', 2021, 42000, 'Recibido'),
('BCD12', '98765432-1', 'MOTOCICLETA', 'Yamaha', 'MT-03', 2023, 12500, 'En reparación'),
('AB1234', '12345678-9', 'CAMION', 'Mercedes-Benz', 'Actros', 2019, 185000, 'Listo');

INSERT IGNORE INTO auto (patente, cantidad_puertas, combustible) VALUES
('BCDF12', 4, 'bencina');

INSERT IGNORE INTO motocicleta (patente, cilindrada, tipo_uso) VALUES
('BCD12', 321, 'deportiva');

INSERT IGNORE INTO camion (patente, capacidad_carga, cantidad_ejes) VALUES
('AB1234', 25.5, 4);
