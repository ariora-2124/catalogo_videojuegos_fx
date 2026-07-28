package bd.dao;

import bd.ConexionDB;
import clases.Desarrolladora;
import java.sql.*;
import java.util.ArrayList;

/**
 * Clase DAO para las Desarrolladoras corresponde a la tabla de la bbdd desarrolladoras
 * contiene su CRUD completo
 */

public class DesarrolladoraDAO {

    // metodo para insertar nuevas desarrolladoras

    public void insertar (Desarrolladora desarrolladora) throws SQLException {

        //consulta INSERT SQL

        String insercionSQL = "INSERT INTO desarrolladoras (nombre_desarrolladora) VALUES (?)";

        /*
         * try/catch para manejar las excepciones SQL
         * en el bloque try preparamos la consulta
         * le pasamos los datos del objeto desarrolladora
         * ejecutamos el update
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insercionSQL);) {

            ps.setString(1, desarrolladora.getNombreDesarrolladora());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la inserción de la desarrolladora");
            throw new RuntimeException(e);

        }

    }

    // metodo para buscar desarrolladoras

    public ArrayList<Desarrolladora> buscarTodos() throws SQLException {

        // Consulta SQL que selecciona id y nombre de la tabla desarrolladoras
        // ArrayList para guardar la consulta

        String buscarTabla = "SELECT id_desarrolladora, nombre_desarrolladora FROM desarrolladoras";
        ArrayList<Desarrolladora> listaDesarrolladoras = new ArrayList<Desarrolladora>();

        /*
         * try/catch whith resourcess que cerrará los recursos de forma automática
         * conexion con la bbdd, la preparacion de la consulta y el resultset
         * el bucle revisa todos los cursores de la bbdd hasta que no haya más resultados
         * en cada iteración crea un nuevo objeto desarrolladora y lo añade al array
         * al finalizar devuelve el array
         */

        try (Connection conexion = ConexionDB.conectar();
             PreparedStatement ps = conexion.prepareStatement(buscarTabla);
             ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                // objeto desarrolladora que obtiene sus parametros de rs con getInt y getString
                // despues se añade a la lista de desarrolladoras

                Desarrolladora d = new Desarrolladora(rs.getInt("id_desarrolladora"),rs.getString("nombre_desarrolladora"));
                listaDesarrolladoras.add(d);
            }

            return  listaDesarrolladoras;

        } catch (SQLException e) {
            System.out.println("Error al buscar desarrolladoras");
            throw new RuntimeException(e);
        }

    }

    // metodo para actualizar desarrolladoras

    public void actualizar (Desarrolladora desarrolladora) throws SQLException {

        //  Consulta UPDATE para la tabla desarrolladoras

        String actualizarSQL = "UPDATE desarrolladoras SET nombre_desarrolladora = ? WHERE id_desarrolladora = ?";

        /*
         *  try/catch whith resourcess con la conexion y
         *  la consulta preparada para cerrarse de forma automática
         *  preparamos los 2 valores y obtenemos su valores con los getters
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(actualizarSQL);) {

            ps.setString(1, desarrolladora.getNombreDesarrolladora());
            ps.setInt(2, desarrolladora.getIdDesarrolladora());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la actualización de la desarrolladora");
            throw new RuntimeException(e);

        }

    }

    // metodo para borrar desarrolladoras

    public void borrar (Desarrolladora desarrolladora) throws SQLException {

        // Consulta DELETE para las desarrolladoras

        String borrarSQL = "DELETE FROM desarrolladoras WHERE id_desarrolladora = ?";

        /*
        * try/catch whith resourcess con la conexión y
        * la consulta preparada para cerrarse automaticamente
        * asignamos el valor de la id y ejecuntamos
        */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(borrarSQL);) {

            ps.setInt(1, desarrolladora.getIdDesarrolladora());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló el borrado de la desarrolladora");
            throw new RuntimeException(e);

        }

    }

}
