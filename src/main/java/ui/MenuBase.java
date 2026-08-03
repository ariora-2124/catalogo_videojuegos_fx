package ui;

import controllers.ControllerBase;
import controllers.ControllerInicio;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * Esta es la clase que se utiliza como base para todas las demás
 * tiene la estructura y los métodos comunes para los demás menús de la UI
 */

public abstract class MenuBase {

    // atributos de la clase

    protected Stage stage;
    protected ControllerBase controller;

    // constructores de MenuBase

    protected MenuBase (Stage stage) {
        this.stage = stage;
    }

    protected MenuBase (Stage stage, ControllerBase controller) {
        this.stage = stage;
        this.controller = controller;
    }


    // metodos abstractos para los titulos, contenido y salida

    protected abstract String getTitulo();
    protected abstract Parent getContenido();

    // metodo con los botones de salida

    protected  Parent getSalida() {

        Button salir = new Button("Salir");
        salir.setOnAction(
                e -> controller.salirPrograma());

        Button volver = new Button("Volver");
        volver.setOnAction(
                e -> controller.volverMenuInicio());

        HBox hbox = new HBox();
        hbox.getChildren().addAll(salir,volver);

        return hbox;
    }

    /*
    * estructura de cajas por defecto para todos los menus
    * build es el metodo que se encarga de montar la estructura de los menus
    */

    public Parent build() {

        VBox bloquePrincipal = new VBox(); // bloque principal que envuelve a todos


        // bloques horizontales que representan el titulo, contenido y salida de los menús

        HBox bloqueTitulo = new HBox(new Text(getTitulo()));
        HBox bloqueContenido = new HBox((getContenido()));
        HBox bloqueSalida = new HBox((getSalida()));

        bloquePrincipal.getChildren().addAll(bloqueTitulo,bloqueContenido,bloqueSalida);
        return bloquePrincipal;
    }

}
