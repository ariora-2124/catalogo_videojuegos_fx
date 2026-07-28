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
MERGE INTO juegos (id_juego, nombre_juego, nombre_director, precio, pagina_web, multijugador, descripcion_juego, nota_metacritic, nota_personal, id_desarrolladora) KEY (id_juego) VALUES(1,'Pokémon Esmeralda','Junichi Masuda', 39.95, 'https://www.pokemon.com/es/videojuegos-pokemon/pokemon-edicion-esmeralda', true, 'La edición Pokémon Edición Esmeralda devuelve a los Entrenadores a la región de Hoenn en una aventura ampliada en la que deberán hacer frente al Equipo Magma y al Equipo Aqua. Pokémon Edición Esmeralda presenta además una trama incluso más emocionante, protagonizada por el legendario Rayquaza y en la que se pueden conseguir más Pokémon legendarios como Latios y Latias.',76,9.0,1);
MERGE INTO juegos (id_juego, nombre_juego, nombre_director, precio, pagina_web, multijugador, descripcion_juego, nota_metacritic, nota_personal, id_desarrolladora) KEY (id_juego) VALUES(2,'Street Fighter V','Takayuki Nakayama', 59.95, 'https://game.capcom.com/sfv_guide/es-eu/', true, 'Los e-Sports han alcanzado una gran popularidad y STREET FIGHTER V domina la escena de los juegos de lucha. Compite en apasionantes combates en red, no te pierdas los enfrentamientos de otros jugadores o simplemente disfruta de la historia del juego. Cuanta más gente juegue, más divertido será, así que... ¿a qué estás esperando?', 77,4.0,5);
MERGE INTO juegos (id_juego, nombre_juego, nombre_director, precio, pagina_web, multijugador, descripcion_juego, nota_metacritic, nota_personal, id_desarrolladora) KEY (id_juego) VALUES(3,'Fire Emblem: Three Houses','Toshiyuki Kusakihara', 59.95, 'https://www.nintendo.com/es-es/Juegos/Juegos-de-Nintendo-Switch/Fire-Emblem-Three-Houses-1175482.html?srsltid=AfmBOorOgLhOrfKpP-j-iV8Q5cPw1sImeNivN-okAlRHqT7RxC4HcbZU', false, 'La tierra de Fódlan está dividida entre tres grandes potencias. En su centro se halla el Monasterio de Garreg Mach, que acoge la sede principal de los Caballeros de Seiros y de la Iglesia de Seiros, la religión dominante de Fódlan.', 89,9.9,4);
MERGE INTO juegos (id_juego, nombre_juego, nombre_director, precio, pagina_web, multijugador, descripcion_juego, nota_metacritic, nota_personal, id_desarrolladora) KEY (id_juego) VALUES(4,'Call of Duty: Black Ops 2','Dave Anthony', 49.95, 'https://www.activision.com/es/games/call-of-duty/call-of-duty-black-ops-2', true, 'Superando las expectativas de los fans con respecto a esta franquicia que ha batido todos los récords, Call of Duty®: Black Ops II lleva a los jugadores a un futuro cercano, la Guerra Fría del siglo XXI, donde la tecnología y las armas han dado pie a una nueva generación bélica.', 83,8.0,3);
MERGE INTO juegos (id_juego, nombre_juego, nombre_director, precio, pagina_web, multijugador, descripcion_juego, nota_metacritic, nota_personal, id_desarrolladora) KEY (id_juego) VALUES(5,'Divinity Original Sin II','Swn Vincke', 59.95, 'https://divinity.com/es/original-sin-ii', true, 'El Divino ha muerto, el Vacío se aproxima y los poderes que moran en tu interior están a punto de despertar.', 93,9.0,2);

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