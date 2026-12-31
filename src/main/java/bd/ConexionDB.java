package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexion con la bbdd de H2
 * la bbdd se guarda en /data/catalogo
 */

public class ConexionDB {

    // Variables para conectar con H2
    // Estoy pensando si endurecer un poco las credenciales por defecto como buena práctica

    private static final String URL = "jdbc:h2:./data/catalogo";
    private static final String USER = "sa";
    private static final String PASS = "";

    /*
    Metodo conectar con tipo Connection de la clase con el mismo nombre
    lanza SQLException para las checked
    devuelve una conexion con la clase DriverManager con su
    metodo getConnection y los parametros
    */

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

}
