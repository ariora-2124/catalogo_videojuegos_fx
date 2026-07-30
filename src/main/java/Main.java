import bd.InicializadorDB;
import ui.MenuPrincipalFX;

import java.io.IOException;

/**
 * Clase Main del proyecto encargada de arrancar la app
 * su objetivo es crear los objetos de gestor y menú
 * y acceder a ellos mediante llamadas
 */

public class Main {
    public static void main(String[] args) {


        try {

            InicializadorDB.inicializar();
            MenuPrincipalFX.launch(MenuPrincipalFX.class, args);

        } catch (IOException e) {

            System.out.println("Error IO en el MAIN");
            throw new RuntimeException(e);

        } catch (Exception e) {

            System.out.println("Error en el MAIN");
            throw new RuntimeException(e);
        }


    }
}
