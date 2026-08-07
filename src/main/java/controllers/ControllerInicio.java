package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta clase es el menú principal de la aplicación desde
 * ella se accede a los otros menús también se puede volver a ella desde los menús
 */

public class ControllerInicio extends ControllerBase {

    // contructor de la clase con stage como parametro

    public ControllerInicio(Stage stage) {
        super(stage);

    }

    /*

    ## Sin Finalizar ##

    Estos metodos muestran los diferentes menús del programa,
    crean una nueva escena y llaman a su clase menu pasando el contraldor,
    el stage y usando el metodo build de esa clase

     */

    public void mostrarMenuGenero (Stage stage, ControllerGenero controller) {

        stage.setScene(new Scene(new MenuGenero(stage, controller).build()));

    }

    public void mostrarMenuPlataforma (Stage stage, ControllerPlataforma controller) {

        stage.setScene(new Scene(new MenuPlataforma(stage, controller).build()));

    }

    public void mostrarMenuJuego (Stage stage, ControllerJuego controller) {

        stage.setScene(new Scene(new MenuJuego(stage, controller).build()));

    }

    public void mostrarMenuDesarrolladoras (Stage stage, ControllerDesarrollador controller) {

        stage.setScene(new Scene(new MenuDesarrollador(stage, controller).build()));

    }

}
