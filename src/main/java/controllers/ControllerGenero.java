package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta es la clase Controller encargada de gestionar la lógica de las acciones
 * de los eventos que se realizan en la clase MenuGenero.
 */

public class ControllerGenero extends ControllerBase {

    private Stage stage;

    public ControllerGenero(Stage stage) {
        super(stage);
    }


    public void pruebaSalir () {

        Platform.exit();

    }

    public void pruebaVolver () {

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerInicio(stage)).build()));

    }



}
