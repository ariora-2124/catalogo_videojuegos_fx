CREATE TABLE IF NOT EXISTS usuarios (
id_usuario int PRIMARY KEY AUTO_INCREMENT,
nombre_usuario VARCHAR_IGNORECASE(50) NOT null UNIQUE,
contrasena_hash VARCHAR(60) NOT null,
pregunta_seguridad VARCHAR(150) NOT null,
respuesta_hash VARCHAR(60) NOT null,
rol VARCHAR(10) DEFAULT 'USUARIO' NOT null,
bloqueado BOOLEAN DEFAULT FALSE NOT null,
fecha_alta TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT null,
CONSTRAINT chk_rol CHECK (rol IN ('USUARIO', 'ADMIN'))
);

CREATE TABLE IF NOT EXISTS plataformas (
id_plataforma int PRIMARY KEY AUTO_INCREMENT,
nombre_plataforma VARCHAR_IGNORECASE(100) NOT null UNIQUE
);
CREATE TABLE IF NOT EXISTS generos (
id_genero int PRIMARY KEY AUTO_INCREMENT,
nombre_genero VARCHAR_IGNORECASE(100) NOT null UNIQUE
);

CREATE TABLE IF NOT EXISTS desarrolladoras (
id_desarrolladora int PRIMARY KEY AUTO_INCREMENT,
nombre_desarrolladora VARCHAR_IGNORECASE(100) NOT null UNIQUE
);

CREATE TABLE IF NOT EXISTS juegos (
id_juego int PRIMARY KEY AUTO_INCREMENT,
steam_appid int UNIQUE,
nombre_juego VARCHAR(100) NOT null,
descripcion_juego TEXT,
fecha_lanzamiento DATE,
nota_metacritic int,
ruta_portada VARCHAR(255),
id_desarrolladora int,
CONSTRAINT fk_desarrolladora
FOREIGN KEY(id_desarrolladora)
REFERENCES desarrolladoras(id_desarrolladora)
);

CREATE TABLE IF NOT EXISTS juegos_generos (
id_juego int,
id_genero int,
PRIMARY KEY(id_juego,id_genero),
CONSTRAINT fk_juego
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego) ON DELETE CASCADE,
CONSTRAINT fk_genero
FOREIGN KEY(id_genero) REFERENCES generos(id_genero)
);

CREATE TABLE IF NOT EXISTS juegos_plataformas (
id_juego int,
id_plataforma int,
PRIMARY KEY(id_juego,id_plataforma),
CONSTRAINT fk_juego_plataforma
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego) ON DELETE CASCADE,
CONSTRAINT fk_plataforma
FOREIGN KEY(id_plataforma) REFERENCES plataformas(id_plataforma)
);

CREATE TABLE IF NOT EXISTS coleccion (
id_coleccion int PRIMARY KEY AUTO_INCREMENT,
id_usuario int NOT null,
id_juego int NOT null,
id_plataforma int NOT null,
estado VARCHAR(10) DEFAULT 'PENDIENTE' NOT null,
valoracion DECIMAL(3,1),
horas_jugadas int DEFAULT 0 NOT null,
comentario TEXT,
fecha_anadido TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT null,
CONSTRAINT uq_coleccion_usuario_juego UNIQUE (id_usuario, id_juego),
CONSTRAINT chk_estado CHECK (estado IN ('PENDIENTE', 'JUGANDO', 'TERMINADO', 'ABANDONADO')),
CONSTRAINT chk_valoracion CHECK (valoracion BETWEEN 0 AND 10),
CONSTRAINT chk_horas CHECK (horas_jugadas >= 0),
CONSTRAINT fk_coleccion_usuario
FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
CONSTRAINT fk_coleccion_juego
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego),
CONSTRAINT fk_coleccion_plataforma
FOREIGN KEY(id_plataforma) REFERENCES plataformas(id_plataforma)
);

CREATE TABLE IF NOT EXISTS lista_deseados (
id_usuario int,
id_juego int,
precio_maximo DECIMAL(10,2),
fecha_anadido TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT null,
PRIMARY KEY(id_usuario,id_juego),
CONSTRAINT chk_precio_maximo CHECK (precio_maximo >= 0),
CONSTRAINT fk_deseados_usuario
FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
CONSTRAINT fk_deseados_juego
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego)
);