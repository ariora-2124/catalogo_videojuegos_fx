import bd.InicializadorDB;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.MenuInicio;

import java.io.IOException;

/**
 * Clase Main del proyecto encargada de arrancar la app
 * su objetivo es crear los objetos de gestor y menú
 * y acceder a ellos mediante llamadas
 */

public class Main extends Application {
    public static void main(String[] args) {



        try {

            InicializadorDB.inicializar();

        } catch (IOException e) {

            // Se captura IO por InicializadorDB.
            System.out.println("Error IO en el MAIN");
            throw new RuntimeException(e);

        }

        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        MenuInicio menuPrincipal = new MenuInicio(stage);
        stage.setScene(new Scene(menuPrincipal()));
        stage.setMaximized(true);
        stage.setTitle("Catalogo Videojuegos FX");
        stage.show();

    }

    private Parent menuPrincipal() {
        return null;
    }

}
