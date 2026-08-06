package ui;

import controllers.ControllerDesarrollador;
import controllers.ControllerGenero;
import controllers.ControllerInicio;
import controllers.ControllerPlataforma;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 * Esta clase es la clase que representa el menú inicial del programa
 * será la primera ventana que verá el usuario, desde ella se pueden ir
 * a las gestiones de los demás menús o salir del programa
 */

public class MenuInicio extends MenuBase {

    private ControllerInicio controllerInicio;

    // constructor de la clase

    public MenuInicio(Stage stage) {
        super(stage);
    }

    public MenuInicio(Stage primaryStage, ControllerInicio controller) {
        super(primaryStage,controller);
        this.controllerInicio = controller;
    }


    @Override
    protected String getTitulo() {
        return "Menu Inicio";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();

         /*
         estos botones son los accesos a los demás menús desde el menu inicio
         cada botón llama a su metodo mostrar de la clase ControllerInicio y
         carga una nueva escena con el menu correspondiente
         */

        Button gestionarJuegos = new Button("Gestionar juegos");

        gestionarJuegos.setOnAction(
                e -> controllerInicio.pruebaControllerJuego(stage));

        Button gestionarGeneros = new Button("Gestionar generos");

        gestionarGeneros.setOnAction(
                e -> controllerInicio.mostrarMenuGenero(stage, new ControllerGenero(stage)));


        Button gestionarPlataformas = new Button("Gestionar plataformas");

        gestionarPlataformas.setOnAction(
                e -> controllerInicio.mostrarMenuPlataforma(stage, new ControllerPlataforma(stage)));


        Button gestionarDesarrolladores = new Button("Gestionar desarrolladores");

        gestionarDesarrolladores.setOnAction(
                e -> controllerInicio.mostrarMenuDesarrolladoras(stage, new ControllerDesarrollador(stage)));

        bloquePrincipal.getChildren().addAll(
                gestionarJuegos,gestionarGeneros,
                gestionarPlataformas,gestionarDesarrolladores);

        return bloquePrincipal;
    }

    @Override
    protected Parent getSalida() {
        Button salir = new Button("Salir");

        salir.setOnAction(e -> controller.salirPrograma());

        return salir;
    }

}
