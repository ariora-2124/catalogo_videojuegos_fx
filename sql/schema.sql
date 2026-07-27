CREATE TABLE IF NOT EXISTS plataformas (
id_plataforma int PRIMARY KEY AUTO_INCREMENT,
nombre_plataforma VARCHAR(100) NOT null
);

CREATE TABLE IF NOT EXISTS generos (
id_genero int PRIMARY KEY AUTO_INCREMENT,
nombre_genero VARCHAR(100) NOT null
);

CREATE TABLE IF NOT EXISTS desarrolladoras (
id_desarrolladora int PRIMARY KEY AUTO_INCREMENT,
nombre_desarrolladora VARCHAR(100) NOT null
);

CREATE TABLE IF NOT EXISTS juegos (
id_juego int PRIMARY KEY AUTO_INCREMENT,
nombre_juego VARCHAR(100) NOT null,
nombre_director VARCHAR(100),
precio decimal(10,2) NOT null,
pagina_web VARCHAR(255),
multijugador TINYINT(1) NOT null,
descripcion_juego TEXT,
nota_metacritic int,
nota_personal decimal(10,2),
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
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego),
CONSTRAINT fk_genero
FOREIGN KEY(id_genero) REFERENCES generos(id_genero)
);

CREATE TABLE IF NOT EXISTS juegos_plataformas (
id_juego int,
id_plataforma int,
PRIMARY KEY(id_juego,id_plataforma),
CONSTRAINT fk_juego_plataforma
FOREIGN KEY(id_juego) REFERENCES juegos(id_juego),
CONSTRAINT fk_plataforma
FOREIGN KEY(id_plataforma) REFERENCES plataformas(id_plataforma)
);