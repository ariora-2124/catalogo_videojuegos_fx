package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta clase es la base para todos los controladores
 * contendrá el codigo heredable para los demás
 */

public class ControllerInicio {

    private Stage stage;

    public ControllerInicio(Stage stage) {
        this.stage = stage;
    }


    /*

    ## Sin Finalizar ##

    Estos metodos muestran los diferentes menús del programa,
    crean una nueva escena y llaman a su clase menu pasando el contraldor,
    el stage y usando el metodo build de esa clase

     */

    public void mostrarMenuGenero (Stage stage, ControllerInicio controller) {

        stage.setScene(new Scene(new MenuGenero(stage, controller).build()));

    }

    public void pruebaControllerPlataforma(Stage stage) {

        stage.setScene(new Scene(new MenuPlataforma(stage).build()));

    }

    public void pruebaControllerJuego(Stage stage) {

        stage.setScene(new Scene(new MenuJuego(stage).build()));

    }

    public void pruebaControllerDesarrolladora(Stage stage) {

        stage.setScene(new Scene(new MenuDesarrollador(stage).build()));

    }

    public void pruebaSalir () {

        Platform.exit();

    }

    public void pruebaVolver () {

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerInicio(stage)).build()));

    }



}
