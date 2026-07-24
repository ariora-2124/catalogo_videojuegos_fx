package bd.dao;

import bd.ConexionDB;
import clases.Genero;
import clases.Juego;
import clases.Plataforma;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Clase DAO para los juegos corresponde a la tabla de la bbdd juegos
 * también tiene inserciones en las tablas juegos_generos y juegos_plataformas
 * contiene su CRUD completo
 */

public class JuegoDAO {

// metodo para insertar juegos

    public void insertar (Juego juegos) throws SQLException {

        //consulta INSERT SQL

        String insertarSQL =
                "INSERT INTO juegos (nombre_juego,nombre_director, precio,\n" +
                "ficha_steam, multijugador,descripcion_juego, \n" +
                "nota_metacritic,nota_personal,id_desarrolladora)\n" +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        /*
         * try/catch para manejar las excepciones SQL
         * en el bloque try preparamos la consulta
         * le pasamos los datos del objeto juego
         * ejecutamos el update
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insertarSQL)) {

            ps.setString(1, juegos.getNombreJuego());
            ps.setString(2, juegos.getNombreDirector());
            ps.setDouble(3, juegos.getPrecio());
            ps.setString(4, juegos.getFichaSteam());
            ps.setBoolean(5, juegos.isMultijugador());
            ps.setString(6, juegos.getDescripcionJuego());
            ps.setInt(7, juegos.getNotaMetacritic());
            ps.setDouble(8, juegos.getNotaPersonal());
            ps.setInt(9, juegos.getIdDesarrolladora());

            ps.executeUpdate();


        } catch (SQLException e) {
            System.out.println("Falló la inserción del juego");
            throw new RuntimeException(e);
        }

    }

    // metodo buscar juegos

    public ArrayList<Juego> buscarTodos() throws SQLException {

        // Consulta SQL que selecciona id y nombre, nombre director, precio, ficha steam,
        // multijugador, descripcion juego, notas y ide desarrolladora
        // ArrayList para guardar la consulta

        ArrayList<Juego> listajuegos = new ArrayList<>();
        String busquedaSQL =
                "SELECT id_juego, nombre_juego, \n" +
                "nombre_director, precio, \n" +
                "ficha_steam, multijugador, \n" +
                "descripcion_juego, nota_metacritic, \n" +
                "nota_personal, id_desarrolladora\n" +
                "FROM juegos";

        /*
         * try/catch whith resourcess que cerrará los recursos de forma automática
         * conexion con la bbdd, la preparacion de la consulta y el resultset
         * el bucle revisa todos los cursores de la bbdd hasta que no haya más resultados
         * en cada iteración crea un nuevo objeto juego y lo añade al array
         * al finalizar devuelve el array
         */

        try(Connection connection = ConexionDB.conectar();
            PreparedStatement ps = connection.prepareStatement(busquedaSQL);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Juego j = new Juego(rs.getInt("id_juego"), rs.getString("nombre_juego"),
                        rs.getString("nombre_director"), rs.getDouble("precio"),
                        rs.getString("ficha_steam"), rs.getBoolean("multijugador"),
                        rs.getString("descripcion_juego"), rs.getInt("nota_metacritic"),
                        rs.getDouble("nota_personal"), rs.getInt("id_desarrolladora"),
                        new ArrayList<>(), new ArrayList<>());

                listajuegos.add(j);

            }

        } catch (SQLException e) {
            System.out.println("Falló la búsqueda de juegos");
            throw new RuntimeException(e);
        }

        return listajuegos;
    }

    // metodo para actualizar juegos

    public void actualizar (Juego juegos) throws SQLException{

        // Empezando a usar el block text para mayor legibilidad
        // Consulta UPDATE para la tabla desarrolladoras

        String actualizarSQL = """
                                UPDATE juegos
                                SET nombre_juego = ?, nombre_director = ?, precio = ?,
                                ficha_steam = ?, multijugador = ?, descripcion_juego = ?,
                                nota_metacritic = ?, nota_personal = ?, id_desarrolladora = ?
                                WHERE id_juego = ?
                                """;

        /*
         *  try/catch whith resourcess con la conexion y
         *  la consulta preparada para cerrarse de forma automática
         *  preparamos los 2 valores y obtenemos su valores con los getters
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(actualizarSQL)) {

            //set
            ps.setString(1,juegos.getNombreJuego());
            ps.setString(2,juegos.getNombreDirector());
            ps.setDouble(3,juegos.getPrecio());
            ps.setString(4, juegos.getFichaSteam());
            ps.setBoolean(5, juegos.isMultijugador());
            ps.setString(6, juegos.getDescripcionJuego());
            ps.setInt(7, juegos.getNotaMetacritic());
            ps.setDouble(8, juegos.getNotaPersonal());
            ps.setInt(9, juegos.getIdDesarrolladora());

            //where
            ps.setInt(10,juegos.getIdJuego());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la actualización del juego");
            throw new RuntimeException(e);
        }
    }


    // metodo delete para juegos

    public void borrar (Juego juegos) throws SQLException {

        // Consulta DELETE para las desarrolladoras

        String borrarSQL = """
                DELETE
                FROM juegos
                WHERE id_juego = ?
                """;

        /*
         * try/catch whith resourcess con la conexión y
         * la consulta preparada para cerrarse automaticamente
         * asignamos el valor de la id y ejecuntamos
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(borrarSQL)) {

            ps.setInt(1,juegos.getIdJuego());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló el borrado del juego");
            throw new RuntimeException(e);
        }

    }


    // insertar generos de juegos

    public void insertarGenero (Juego juegos, Genero genero) throws SQLException {

        // Consulta INSERT para los generos de juegos

        String insertarGeneroSQL = """
                INSERT INTO juegos_generos (id_juego, id_genero)
                VALUES (?,?)
                
                """;

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insertarGeneroSQL)) {

            ps.setInt(1,juegos.getIdJuego());
            ps.setInt(2,genero.getIdGenero());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Falló la inserción del genero del juego");
            throw new RuntimeException(e);
        }
    }


    // insertar plataformas de juegos

    public void insertarPlataforma (Juego juegos, Plataforma plataformas) throws SQLException {

        // Consulta INSERT para las plataformas de juegos

        String insertarPlataformaSQL = """
                INSERT INTO juegos_plataformas (id_juego, id_plataforma)
                VALUES (?,?)
                """;

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insertarPlataformaSQL)) {

            ps.setInt(1,juegos.getIdJuego());
            ps.setInt(2,plataformas.getIdPlataforma());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Falló la inserción de las plataformas del juego");
            throw new RuntimeException(e);
        }
    }

    // metodo para buscar generos de juegos

    public ArrayList<Genero> buscarGeneroJuegos (Juego juegos) throws SQLException {

        // Consulta SELECT para los generos de juegos

        ArrayList<Genero> listaGeneros = new ArrayList<>();
        String buscarGeneroSQL = """
                SELECT juegos.id_juego, juegos.nombre_juego, generos.id_genero, generos.nombre_genero
                FROM juegos
                INNER JOIN juegos_generos ON juegos.id_juego = juegos_generos.id_juego
                INNER JOIN generos ON juegos_generos.id_genero = generos.id_genero
                WHERE juegos.id_juego = ?;
                """;


        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(buscarGeneroSQL);
           ) {

            ps.setInt(1, juegos.getIdJuego());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Genero g = new Genero(
                        rs.getInt("id_genero"),
                        rs.getString("nombre_genero"));

                listaGeneros.add(g);


            }


        } catch (SQLException e) {
            System.out.println("Falló la busqueda de generos del juego");
            throw new RuntimeException(e);
        }


        return listaGeneros;
    }


    // metodo para buscar plataformas de juegos

    public ArrayList<Plataforma> buscarPlataformasJuegos (Juego juegos) throws SQLException {

        // Consulta SELECT para los plataformas de juegos

        ArrayList<Plataforma> listaPlataformas = new ArrayList<>();
        String buscarPlataformasSQL = """
                SELECT juegos.id_juego, juegos.nombre_juego, plataformas.id_plataforma, plataformas.nombre_plataforma
                FROM juegos
                INNER JOIN juegos_plataformas ON juegos.id_juego = juegos_plataformas.id_juego
                INNER JOIN plataformas ON juegos_plataformas.id_plataforma = plataformas.id_plataforma
                WHERE juegos.id_juego = ?;
                """;


        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(buscarPlataformasSQL);
        ) {

            ps.setInt(1, juegos.getIdJuego());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Plataforma p = new Plataforma(
                        rs.getInt("id_plataforma"),
                        rs.getString("nombre_plataforma"));

                listaPlataformas.add(p);


            }


        } catch (SQLException e) {
            System.out.println("Falló la busqueda de plataformas del juego");
            throw new RuntimeException(e);
        }

        return listaPlataformas;
    }


}
