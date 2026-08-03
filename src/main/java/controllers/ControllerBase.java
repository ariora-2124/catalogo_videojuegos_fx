package controllers;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.*;

/**
 * Esta clase es la base para todos los controladores
 * contendrá el codigo heredable para los demás
 */

public abstract class ControllerBase {

    protected Stage stage;

    public ControllerBase(Stage stage) {
        this.stage = stage;
    }




    public void salirPrograma () {

        Platform.exit();

    }

    public void volverMenuInicio () {

        stage.setScene(new Scene(new MenuInicio(stage, new ControllerInicio(stage)).build()));

    }



}
