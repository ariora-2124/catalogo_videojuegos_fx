package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta clase es la base para todos los controladores
 * contendrá el codigo heredable para los demás
 */

public class ControllerBase {

    private Stage stage;

    public ControllerBase(Stage stage) {
        this.stage = stage;
    }


    // codigo provisional

    public void pruebaControllerGenero(Stage stage, ControllerBase controller) {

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

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerBase(stage)).build()));

    }



}
