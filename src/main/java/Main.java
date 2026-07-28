import bd.InicializadorDB;
import menu.Gestor;
import menu.Menu;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Clase Main del proyecto encargada de arrancar la app
 * su objetivo es crear los objetos de gestor y menú
 * y acceder a ellos mediante llamadas
 */

public class Main {
    public static void main(String[] args) {

        //Objetos gestor y menuS
        //Menu tiene a gestor como firma

        Gestor gestor = new Gestor();
        Menu menu = new Menu(gestor);

        // try/catch para las excepciones checked de SQL

        try {
            InicializadorDB.inicializar();
            menu.menuPrincipal();

        } catch (SQLException e) {

            System.out.println("Excepción SQL en Main");
            throw new RuntimeException(e);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
