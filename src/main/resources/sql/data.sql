
-- Datos iniciales que necesita la app para funcionar
-- Añade géneros de básicos, plataformas básicas y usuarios con encriptación con contraseñas que hay que cambiar al entrar

MERGE INTO usuarios (nombre_usuario, contrasena_hash, pregunta_seguridad,
    respuesta_hash, rol) KEY (nombre_usuario) VALUES(
    'admin',
    '$2a$10$ulaIkU2vcwozL13a8IhebOe47hOMrSPkvTz2gSvAS/5VqlPYwTsTO',
    '¿Cuál fue tu primer videojuego?',
    '$2a$10$DuCVKfquKgwcwh6vaNzYb.mxjErC6ONpluSAfLe4jTb7S4A25aLTG','ADMIN'
    );

-- Se ha añadido key a los nombres para que no cree otro genero con el mismo nombre
-- Los juegos y desarrolladores de ejemplo han sido movidos al nuevo archivo data_ejemplo.

-- Insertar generos
MERGE INTO generos (nombre_genero) KEY (nombre_genero) VALUES('Acción');
MERGE INTO generos (nombre_genero) KEY (nombre_genero) VALUES('RPG');
MERGE INTO generos (nombre_genero) KEY (nombre_genero) VALUES('Shooter');
MERGE INTO generos (nombre_genero) KEY (nombre_genero) VALUES('Estrategia');
MERGE INTO generos (nombre_genero) KEY (nombre_genero) VALUES('Peleas');

-- Insertar plataformas
MERGE INTO plataformas (nombre_plataforma) KEY (nombre_plataforma) VALUES('PC');
MERGE INTO plataformas (nombre_plataforma) KEY (nombre_plataforma) VALUES('PlayStation');
MERGE INTO plataformas (nombre_plataforma) KEY (nombre_plataforma) VALUES('Xbox');
MERGE INTO plataformas (nombre_plataforma) KEY (nombre_plataforma) VALUES('Nintendo Switch');
MERGE INTO plataformas (nombre_plataforma) KEY (nombre_plataforma) VALUES('Steam Deck');