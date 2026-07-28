package bd.dao;

import bd.ConexionDB;
import clases.Plataforma;
import java.sql.*;
import java.util.ArrayList;

/**
 * Clase DAO para las plataformas corresponde a la tabla de la bbdd plataformas
 * contiene su CRUD completo
 */

public class PlataformaDAO {

    // Metodo insertar para añadir plataformas

    public void insertar (Plataforma plataforma) throws SQLException {

        //consulta INSERT SQL

        String insercionSQL = "INSERT INTO plataformas (nombre_plataforma) VALUES (?)";

        /*
         * try/catch para manejar las excepciones SQL
         * en el bloque try preparamos la consulta
         * le pasamos los datos del objeto plataforma
         * ejecutamos el update
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(insercionSQL);) {

            ps.setString(1, plataforma.getNombrePlataforma());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la inserción de la plataforma");
            throw new RuntimeException(e);

        }

    }

    // metodo buscar para listar los plataformas de la bbdd

    public ArrayList<Plataforma> buscarTodos() throws SQLException {

        // Consulta SQL que selecciona id y nombre de la tabla desarrolladoras
        // ArrayList para guardar la consulta

        String buscarTabla = "SELECT id_plataforma, nombre_plataforma FROM plataformas";
        ArrayList<Plataforma> listaPlataformas = new ArrayList<Plataforma>();

        /*
         * try/catch whith resourcess que cerrará los recursos de forma automática
         * conexion con la bbdd, la preparacion de la consulta y el resultset
         * el bucle revisa todos los cursores de la bbdd hasta que no haya más resultados
         * en cada iteración crea un nuevo objeto plataforma y lo añade al array
         * al finalizar devuelve el array
         */

        try (Connection conexion = ConexionDB.conectar();
             PreparedStatement ps = conexion.prepareStatement(buscarTabla);
             ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                // objeto desarrolladora que obtiene sus parametros de rs con getInt y getString
                // despues se añade a la lista de desarrolladoras

                Plataforma p = new Plataforma(rs.getInt("id_plataforma"),rs.getString("nombre_plataforma"));
                listaPlataformas.add(p);
            }

            return  listaPlataformas;

        } catch (SQLException e) {
            System.out.println("Falló la búsqueda de plataformas");
            throw new RuntimeException(e);
        }

    }



    // metodo para actualizar plataformas

    public void actualizar (Plataforma plataforma) throws SQLException {

        //  Consulta UPDATE para la tabla plataformas

        String actualizarSQL = "UPDATE plataformas SET nombre_plataforma = ? WHERE  id_plataforma = ?";

        /*
         *  try/catch whith resourcess con la conexion y
         *  la consulta preparada para cerrarse de forma automática
         *  preparamos los 2 valores y obtenemos su valores con los getters
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(actualizarSQL);) {

            ps.setString(1, plataforma.getNombrePlataforma());
            ps.setInt(2, plataforma.getIdPlataforma());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló la actualización de la plataforma");
            throw new RuntimeException(e);

        }

    }

    // metodo para borrar plataformas

    public void borrar (Plataforma plataforma) throws SQLException {

        // Consulta DELETE para las desarrolladoras

        String borrarSQL = "DELETE FROM plataformas WHERE id_plataforma = ?";

        /*
         * try/catch whith resourcess con la conexión y
         * la consulta preparada para cerrarse automaticamente
         * asignamos el valor de la id y ejecuntamos
         */

        try(Connection conexion = ConexionDB.conectar();
            PreparedStatement ps = conexion.prepareStatement(borrarSQL);) {

            ps.setInt(1, plataforma.getIdPlataforma());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Falló el borrado de la plataforma");
            throw new RuntimeException(e);

        }

    }

}
