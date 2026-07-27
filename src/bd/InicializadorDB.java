package bd;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Esta clase leer el archivo schema.sql y ejecuta las sentencias contra h2
 * Esto genera las tablas al arrancar la aplicación por primera vez
 */

public class InicializadorDB {

    // metodo de la clase inicializador

    public static void inicializar() throws IOException {

        // la variable sql pasa a string el contenido de schema.sql
        // la variable sencencias separa las sentencias del archivo en un array por;

        String sql = Files.readString(Path.of("sql/schema.sql"));
        String[] sentencias = sql.split(";");

        /*
        try whith resources de la conexion dentro un bucle for que
        va ejecutando cada sentencia del array
        */

        try(Connection conexion = ConexionDB.conectar()) {

            for (String sentencia : sentencias) {

                try(PreparedStatement ps = conexion.prepareStatement(sentencia)) {
                    ps.executeUpdate();

                } catch (SQLException e) {
                    System.out.println("Falló la ejecución de la sentencia");
                    throw new RuntimeException(e);
                }

            }

        } catch (SQLException e) {
            System.out.println("Error SQL al ejecutar InicializadorDB");
            throw new RuntimeException(e);
        }
    }
}
