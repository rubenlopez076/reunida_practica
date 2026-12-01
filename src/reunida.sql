--creacion de la tabla
CREATE TABLE reservaciones (
    id SERIAL PRIMARY KEY,
    fecha VARCHAR(20) NOT NULL,
    hora VARCHAR(10) NOT NULL,
    duracion VARCHAR(30) NOT NULL,
    sala VARCHAR(60) NOT NULL,
    anfitrion VARCHAR(100) NOT NULL,
    empresa VARCHAR(100) NOT NULL,
    servicios VARCHAR(150),
    requerimientos TEXT,
    estado VARCHAR(20) NOT NULL
);

--verificacion
SELECT * FROM reservaciones;
