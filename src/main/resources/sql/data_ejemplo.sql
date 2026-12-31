-- Datos de ejemplo para probar la aplicación, se cargan después de data.sql
-- Los id los genera H2, por eso las relaciones los buscan por el nombre con un SELECT

-- Insertar usuarios, todos con la misma contraseña de prueba y cada uno con su hash
INSERT INTO usuarios
    (nombre_usuario, contrasena_hash,
     pregunta_seguridad, respuesta_hash)
VALUES (
    'ana',
    '$2a$10$KqFHPTigCUlEEBVHGdSFCudB0cUOPrNFoIKJvrrirtRSXD5MIIPZy',
    '¿En qué ciudad naciste?',
    '$2a$10$.xn7tHvntLmXkIKwCKEYB.riBL.zFhOTcVt4U6yGHFtB6gOHj8v2u'
);

INSERT INTO usuarios
    (nombre_usuario, contrasena_hash,
     pregunta_seguridad, respuesta_hash)
VALUES (
    'luis',
    '$2a$10$qC6U9IK0rhiWjaoIZDEAZOkHWkwl3bOKVnXFfCT3fggWk/El08pX.',
    '¿Cómo se llamaba tu primera mascota?',
    '$2a$10$uBu3AwfSol5Td2flehoxqO2zNuC3ntP/lJePpGYjztu6bhkSZ9xhq'
);

INSERT INTO usuarios
    (nombre_usuario, contrasena_hash,
     pregunta_seguridad, respuesta_hash)
VALUES (
    'marta',
    '$2a$10$wzP1uK4HPqfhMbEsUeaL/.MdDpoINYXgh1nkIgh5bWPNfe9Fh5V1a',
    '¿En qué ciudad naciste?',
    '$2a$10$EnQIyIwxaX/SFrzHtdQck.G69FUBSANV919kpl4dF3JyKRn/KTPOS'
);

INSERT INTO usuarios
    (nombre_usuario, contrasena_hash,
     pregunta_seguridad, respuesta_hash)
VALUES (
    'carlos',
    '$2a$10$Zvf4yLt/v6hs/KcglV1Al.Z3TWEjUI/nX1PjdJbLOoC9MbIifMifi',
    '¿Cuál es tu color favorito?',
    '$2a$10$lfKXqeQ15XiOwjKYy4ufVepcEH07F4iP8JvqLxqDrR6wa6URpjmUO'
);

-- Insertar desarrolladoras
INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES ('Game Freak');
INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES ('Larian Studios');
INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES ('Treyarch');
INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES ('Intelligent Systems');
INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES ('Capcom');

-- Insertar juegos
INSERT INTO juegos
    (steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento,
     nota_metacritic, ruta_portada, id_desarrolladora)
VALUES (
    null, 'Pokémon Esmeralda',
    'La edición Pokémon Edición Esmeralda devuelve a los Entrenadores a la región de Hoenn en una aventura ampliada en la que deberán hacer frente al Equipo Magma y al Equipo Aqua. Pokémon Edición Esmeralda presenta además una trama incluso más emocionante, protagonizada por el legendario Rayquaza y en la que se pueden conseguir más Pokémon legendarios como Latios y Latias.',
    '2005-10-21', 76, null,
    (SELECT id_desarrolladora FROM desarrolladoras WHERE nombre_desarrolladora = 'Game Freak')
);

INSERT INTO juegos
    (steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento,
     nota_metacritic, ruta_portada, id_desarrolladora)
VALUES (
    310950, 'Street Fighter V',
    'Los e-Sports han alcanzado una gran popularidad y STREET FIGHTER V domina la escena de los juegos de lucha. Compite en apasionantes combates en red, no te pierdas los enfrentamientos de otros jugadores o simplemente disfruta de la historia del juego. Cuanta más gente juegue, más divertido será, así que... ¿a qué estás esperando?',
    '2016-02-15', 77, null,
    (SELECT id_desarrolladora FROM desarrolladoras WHERE nombre_desarrolladora = 'Capcom')
);

INSERT INTO juegos
    (steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento,
     nota_metacritic, ruta_portada, id_desarrolladora)
VALUES (
    null, 'Fire Emblem: Three Houses',
    'La tierra de Fódlan está dividida entre tres grandes potencias. En su centro se halla el Monasterio de Garreg Mach, que acoge la sede principal de los Caballeros de Seiros y de la Iglesia de Seiros, la religión dominante de Fódlan.',
    '2019-07-26', 89, null,
    (SELECT id_desarrolladora FROM desarrolladoras WHERE nombre_desarrolladora = 'Intelligent Systems')
);

INSERT INTO juegos
    (steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento,
     nota_metacritic, ruta_portada, id_desarrolladora)
VALUES (
    202970, 'Call of Duty: Black Ops 2',
    'Superando las expectativas de los fans con respecto a esta franquicia que ha batido todos los récords, Call of Duty®: Black Ops II lleva a los jugadores a un futuro cercano, la Guerra Fría del siglo XXI, donde la tecnología y las armas han dado pie a una nueva generación bélica.',
    '2012-11-12', 83, null,
    (SELECT id_desarrolladora FROM desarrolladoras WHERE nombre_desarrolladora = 'Treyarch')
);

INSERT INTO juegos
    (steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento,
     nota_metacritic, ruta_portada, id_desarrolladora)
VALUES (
    435150, 'Divinity Original Sin II',
    'El Divino ha muerto, el Vacío se aproxima y los poderes que moran en tu interior están a punto de despertar.',
    '2017-09-14', 93, null,
    (SELECT id_desarrolladora FROM desarrolladoras WHERE nombre_desarrolladora = 'Larian Studios')
);

-- Insertar generos de juegos
INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Pokémon Esmeralda'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'RPG')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Acción')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Peleas')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Fire Emblem: Three Houses'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'RPG')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Fire Emblem: Three Houses'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Estrategia')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Acción')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Shooter')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'Acción')
);

INSERT INTO juegos_generos (id_juego, id_genero) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_genero FROM generos WHERE nombre_genero = 'RPG')
);

-- Insertar plataformas de juegos
INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Pokémon Esmeralda'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Nintendo Switch')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PC')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PlayStation')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Xbox')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Steam Deck')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Fire Emblem: Three Houses'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Nintendo Switch')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PC')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PlayStation')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Xbox')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Steam Deck')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PC')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PlayStation')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Xbox')
);

INSERT INTO juegos_plataformas (id_juego, id_plataforma) VALUES (
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Steam Deck')
);

-- Insertar juegos en las colecciones
INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'ana'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Pokémon Esmeralda'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Nintendo Switch'),
    'TERMINADO', 9.5, 60, 'Lo he terminado dos veces'
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'ana'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PC'),
    'JUGANDO', null, 35, null
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'luis'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PlayStation'),
    'ABANDONADO', 5.0, 12, 'No me engancha el modo en línea'
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'luis'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Xbox'),
    'TERMINADO', 8.5, 90, null
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'marta'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Fire Emblem: Three Houses'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Nintendo Switch'),
    'JUGANDO', 9.0, 48, 'Voy con los Leones Azules'
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'marta'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'Steam Deck'),
    'PENDIENTE', null, 0, null
);

INSERT INTO coleccion
    (id_usuario, id_juego, id_plataforma,
     estado, valoracion, horas_jugadas, comentario)
VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'carlos'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Call of Duty: Black Ops 2'),
    (SELECT id_plataforma FROM plataformas WHERE nombre_plataforma = 'PC'),
    'PENDIENTE', null, 0, null
);

-- Insertar juegos en las listas de deseados, sin precio máximo si es null
INSERT INTO lista_deseados (id_usuario, id_juego, precio_maximo) VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'ana'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Fire Emblem: Three Houses'),
    39.99
);

INSERT INTO lista_deseados (id_usuario, id_juego, precio_maximo) VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'luis'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    15.00
);

INSERT INTO lista_deseados (id_usuario, id_juego, precio_maximo) VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'marta'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Pokémon Esmeralda'),
    null
);

INSERT INTO lista_deseados (id_usuario, id_juego, precio_maximo) VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'carlos'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Street Fighter V'),
    10.00
);

INSERT INTO lista_deseados (id_usuario, id_juego, precio_maximo) VALUES (
    (SELECT id_usuario FROM usuarios WHERE nombre_usuario = 'carlos'),
    (SELECT id_juego FROM juegos WHERE nombre_juego = 'Divinity Original Sin II'),
    null
);