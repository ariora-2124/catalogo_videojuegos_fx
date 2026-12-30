-- Insertar generos
MERGE INTO generos (id_genero, nombre_genero) KEY (id_genero) VALUES(1,'Acción');
MERGE INTO generos (id_genero, nombre_genero) KEY (id_genero) VALUES(2,'RPG');
MERGE INTO generos (id_genero, nombre_genero) KEY (id_genero) VALUES(3,'Shooter');
MERGE INTO generos (id_genero, nombre_genero) KEY (id_genero) VALUES(4,'Estrategia');
MERGE INTO generos (id_genero, nombre_genero) KEY (id_genero) VALUES(5,'Peleas');

-- Insertar plataformas
MERGE INTO plataformas (id_plataforma, nombre_plataforma) KEY (id_plataforma) VALUES(1,'PC');
MERGE INTO plataformas (id_plataforma, nombre_plataforma) KEY (id_plataforma) VALUES(2,'PlayStation');
MERGE INTO plataformas (id_plataforma, nombre_plataforma) KEY (id_plataforma) VALUES(3,'Xbox');
MERGE INTO plataformas (id_plataforma, nombre_plataforma) KEY (id_plataforma) VALUES(4,'Nintendo Switch');
MERGE INTO plataformas (id_plataforma, nombre_plataforma) KEY (id_plataforma) VALUES(5,'Steam Deck');

-- Insertar desarrolladoras
MERGE INTO desarrolladoras (id_desarrolladora, nombre_desarrolladora) KEY (id_desarrolladora) VALUES(1,'Game Freak');
MERGE INTO desarrolladoras (id_desarrolladora, nombre_desarrolladora) KEY (id_desarrolladora) VALUES(2,'Larian Studios');
MERGE INTO desarrolladoras (id_desarrolladora, nombre_desarrolladora) KEY (id_desarrolladora) VALUES(3,'Treyarch');
MERGE INTO desarrolladoras (id_desarrolladora, nombre_desarrolladora) KEY (id_desarrolladora) VALUES(4,'Intelligent Systems');
MERGE INTO desarrolladoras (id_desarrolladora, nombre_desarrolladora) KEY (id_desarrolladora) VALUES(5,'Capcom');

-- Insertar juegos
MERGE INTO juegos (id_juego, steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento, nota_metacritic, ruta_portada, id_desarrolladora) KEY (id_juego) VALUES(1,null,'Pokémon Esmeralda','La edición Pokémon Edición Esmeralda devuelve a los Entrenadores a la región de Hoenn en una aventura ampliada en la que deberán hacer frente al Equipo Magma y al Equipo Aqua. Pokémon Edición Esmeralda presenta además una trama incluso más emocionante, protagonizada por el legendario Rayquaza y en la que se pueden conseguir más Pokémon legendarios como Latios y Latias.','2005-10-21',76,null,1);
MERGE INTO juegos (id_juego, steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento, nota_metacritic, ruta_portada, id_desarrolladora) KEY (id_juego) VALUES(2,310950,'Street Fighter V','Los e-Sports han alcanzado una gran popularidad y STREET FIGHTER V domina la escena de los juegos de lucha. Compite en apasionantes combates en red, no te pierdas los enfrentamientos de otros jugadores o simplemente disfruta de la historia del juego. Cuanta más gente juegue, más divertido será, así que... ¿a qué estás esperando?','2016-02-15',77,null,5);
MERGE INTO juegos (id_juego, steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento, nota_metacritic, ruta_portada, id_desarrolladora) KEY (id_juego) VALUES(3,null,'Fire Emblem: Three Houses','La tierra de Fódlan está dividida entre tres grandes potencias. En su centro se halla el Monasterio de Garreg Mach, que acoge la sede principal de los Caballeros de Seiros y de la Iglesia de Seiros, la religión dominante de Fódlan.','2019-07-26',89,null,4);
MERGE INTO juegos (id_juego, steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento, nota_metacritic, ruta_portada, id_desarrolladora) KEY (id_juego) VALUES(4,202970,'Call of Duty: Black Ops 2','Superando las expectativas de los fans con respecto a esta franquicia que ha batido todos los récords, Call of Duty®: Black Ops II lleva a los jugadores a un futuro cercano, la Guerra Fría del siglo XXI, donde la tecnología y las armas han dado pie a una nueva generación bélica.','2012-11-12',83,null,3);
MERGE INTO juegos (id_juego, steam_appid, nombre_juego, descripcion_juego, fecha_lanzamiento, nota_metacritic, ruta_portada, id_desarrolladora) KEY (id_juego) VALUES(5,435150,'Divinity Original Sin II','El Divino ha muerto, el Vacío se aproxima y los poderes que moran en tu interior están a punto de despertar.','2017-09-14',93,null,2);

-- Insertar generos de juegos
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(1,2);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(2,1);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(2,5);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(3,2);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(3,4);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(4,1);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(4,3);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(5,1);
MERGE INTO juegos_generos (id_juego, id_genero) KEY (id_juego,id_genero) VALUES(5,2);

-- Insertar plataformas de juegos
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(1,4);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(2,1);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(2,2);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(2,3);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(2,5);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(3,4);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(4,1);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(4,2);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(4,3);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(4,5);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(5,1);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(5,2);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(5,3);
MERGE INTO juegos_plataformas (id_juego, id_plataforma) KEY (id_juego,id_plataforma) VALUES(5,5);