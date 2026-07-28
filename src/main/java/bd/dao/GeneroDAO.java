package bd.dao;

import bd.ConexionDB;
import clases.Genero;
import java.sql.*;
import java.util.ArrayList;

/**
 * Clase DAO para los generos corresponde a la tabla de la bbdd generos
 * contiene su CRUD completo
 */

public class GeneroDAO {

    // metodo insertar para añadir Generos

    public void insertar (Genero genero) throws SQLException {

        //consulta INSERT SQL

        String insercionSQL = "INSERT INTO generos (nombre_genero) VALUES (?)";

        /*
         * try/catch para manejar las excepciones SQL
         * en el bloque try preparamos la consulta
         * le pasamos los datos del objeto genero
         * ejecutamos el update
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insercionSQL);) {

            ps.setString(1, genero.getNombreGenero());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la inserción del género");
            throw new RuntimeException(e);

        }

    }


    // metodo buscar para listar los generos de la bbdd

    public ArrayList<Genero> buscarTodos() throws SQLException {

        // Consulta SQL que selecciona id y nombre de la tabla generos
        // ArrayList para guardar la consulta

        String buscarTabla = "SELECT id_genero, nombre_genero FROM generos";
        ArrayList<Genero> listaGeneros = new ArrayList<Genero>();

        /*
         * try/catch whith resourcess que cerrará los recursos de forma automática
         * conexion con la bbdd, la preparacion de la consulta y el resultset
         * el bucle revisa todos los cursores de la bbdd hasta que no haya más resultados
         * en cada iteración crea un nuevo objeto genero y lo añade al array
         * al finalizar devuelve el array
         */

        try (Connection conexion = ConexionDB.conectar();
             PreparedStatement ps = conexion.prepareStatement(buscarTabla);
             ResultSet rs = ps.executeQuery();
        ) {

            // bucle while que recorre mientras haya lineas en rs

            while (rs.next()) {

                // objeto genero que obtiene sus parametros de rs con getInt y getString
                // despues se añade a la lista de generos

                Genero g = new Genero(rs.getInt("id_genero"),rs.getString("nombre_genero"));
                listaGeneros.add(g);
            }

            return  listaGeneros;

        } catch (SQLException e) {

            System.out.println("Falló la búsqueda de generos");
            throw new RuntimeException(e);
        }

    }

    // Metodo para actualizar generos

    public void actualizar (Genero genero) throws SQLException {

        //  Consulta UPDATE para la tabla generos

        String actualizarSQL = "UPDATE generos SET nombre_genero = ? WHERE  id_genero = ?";

        /*
         *  try/catch whith resourcess con la conexion y
         *  la consulta preparada para cerrarse de forma automática
         *  preparamos los 2 valores y obtenemos su valores con los getters
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(actualizarSQL);) {

            ps.setString(1, genero.getNombreGenero());
            ps.setInt(2, genero.getIdGenero());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la actualización del género");
            throw new RuntimeException(e);

        }

    }

    // metodo para borrar generos

    public void borrar (Genero genero) throws SQLException {

        // Consulta DELETE para los generos

        String borrarSQL = "DELETE FROM generos WHERE id_genero = ?";

        /*
         * try/catch whith resourcess con la conexión y
         * la consulta preparada para cerrarse automaticamente
         * asignamos el valor de la id y ejecuntamos
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(borrarSQL);) {

            ps.setInt(1, genero.getIdGenero());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló el borrado del género");
            throw new RuntimeException(e);

        }

    }

}
