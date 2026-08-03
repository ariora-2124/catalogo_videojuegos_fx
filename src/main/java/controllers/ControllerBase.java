package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta clase es la base abstracta que usan el resto de controladores
 * contiene la variable stage en protected para ser heredada durante el flujo de la apliación
 * y los metodos para salir del programa y volver a un menú anterior
 */

public abstract class ControllerBase {

    // atributo Stage Protected para ser usado por los demás controladores

    protected Stage stage;

    // el controlador base requiere un Stage como parametro

    public ControllerBase(Stage stage) {
        this.stage = stage;
    }


    // metodos para salir y volver al menu de inicio

    public void salirPrograma () {

        Platform.exit();

    }

    public void volverMenuInicio () {

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerInicio(stage)).build()));

    }

}
