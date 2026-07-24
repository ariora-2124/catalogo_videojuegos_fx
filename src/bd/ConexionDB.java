package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Esta clase se encarga de definir las variables con las credenciales de la bbdd
 * y realizar la conexión con la bbdd
 */

public class ConexionDB {

    // 3 variables, url, usuario y pass llamando a las variables de entorno

    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASS");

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
