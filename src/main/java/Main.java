import bd.InicializadorDB;
import controllers.ControllerInicio;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.MenuInicio;
import java.io.IOException;

/**
 * Clase Main del proyecto encargada de arrancar la app
 * su objetivo es arrancar las ventanas con launch gracias al metodo start
 * ademas se encarga de inicializar los datos de prueba en la bbdden caso de
 * ser el primer arranque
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

        // objeto de la clase menu inicio con stage como parametro y controller inicio
        MenuInicio menuPrincipal = new MenuInicio(stage,new ControllerInicio(stage));

        // llamada al metodo build de MenuBase encargado de construir la estructura de cajas
        stage.setScene(new Scene(menuPrincipal.build()));

        // la ventana se abre maximizada al maximo de la pantalla
        stage.setMaximized(true);

        // titulo de la ventana
        stage.setTitle("Catalogo Videojuegos FX");
        stage.show();

    }

}
