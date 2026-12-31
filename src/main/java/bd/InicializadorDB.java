package bd;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * Esta clase se encarga de preparar la bbdd en el arranque de la app
 * crea las tablas faltantes con schema.sql, luego, solo si la bd está vacía
 * carga data.sql y después data_ejemplo.sql
 */

public class InicializadorDB {

    // metodo principal de la clase es llamado por Main antes de abrir la ventana

    public static void inicializar() throws IOException {

        /*
         * try with resources de la conexion se usa la misma en todos los archivos
         * schema.sql se ejecuta siempre porque sus tablas van con IF NOT EXISTS
         * los datos solo se cargan la primera vez y no sobreescriben los del usuario
         */

        try(Connection conexion = ConexionDB.conectar()) {

            ejecutarArchivo(conexion, "sql/schema.sql");

            if (estaVacia(conexion)) {
                cargarDatos(conexion);
            }

        } catch (SQLException e) {
            System.out.println("Error SQL al ejecutar InicializadorDB");
            throw new RuntimeException(e);
        }
    }

    // metodo para saber si es el primer arranque
    // siempre hay al menos un administrador en caso de no haber usuarios, no se han cargado los datos

    private static boolean estaVacia(Connection conexion) throws SQLException {

        String contarSQL = "SELECT COUNT(*) FROM usuarios";

        try(PreparedStatement ps = conexion.prepareStatement(contarSQL);
            ResultSet rs = ps.executeQuery()) {

            // COUNT siempre devuelve una fila, next() se coloca en ella
            rs.next();
            return rs.getInt(1) == 0;
        }
    }

    // metodo para cargar los datos primero se cargan los iniciales y despues los de ejemplo, estos ultimos los necesitan

    private static void cargarDatos(Connection conexion) throws SQLException, IOException {

        /*
         * Ambos archivos van en una transacción para que entren todos los datos o ninguno
         * con setAutoCommet en false nada se queda guardado hasta el commit en caso de fallar
         * un rollaback desace lo añadido y lanza error
         */

        conexion.setAutoCommit(false);

        try {

            ejecutarArchivo(conexion, "sql/data.sql");
            ejecutarArchivo(conexion, "sql/data_ejemplo.sql");
            conexion.commit();

        } catch (SQLException | IOException e) {
            conexion.rollback();
            throw e;
        }
    }

    // metodo para leer un archivo sql de resources y ejecutar sus sentencias

    private static void ejecutarArchivo(Connection conexion, String ruta) throws SQLException, IOException {

        String sql;

        /*
         * try with resources para que el archivo se cierre solo
         * getResourceAsStream devuelve null en caso de no encuentrar el archivo
         * se lee en UTF-8 para que las tildes salgan bien en todos los sistemas
         */

        try(InputStream archivo = InicializadorDB.class
                .getClassLoader()
                .getResourceAsStream(ruta)) {

            if (archivo == null) {
                throw new IOException("No se encuentra el archivo " + ruta);
            }

            sql = new String(archivo.readAllBytes(), StandardCharsets.UTF_8);
        }

        // split separa las sentencias por ; y trim elimina los espacios y los saltos de linea de los lados

        for (String sentencia : sql.split(";")) {

            sentencia = sentencia.trim();

            // lo que queda detras del ultimo ; puede estar vacio, no hay nada que ejecutar
            if (sentencia.isEmpty()) {
                continue;
            }

            try(PreparedStatement ps = conexion.prepareStatement(sentencia)) {
                ps.executeUpdate();

            } catch (SQLException e) {
                System.out.println("Falló una sentencia de " + ruta);
                throw e;
            }
        }
    }
}
