package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Por concretar
 */

public class ControllerGenero {

    private Stage stage;

    public ControllerGenero(Stage stage) {
        this.stage = stage;
    }


    public void pruebaSalir () {

        Platform.exit();

    }

    public void pruebaVolver () {

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerInicio(stage)).build()));

    }



}
