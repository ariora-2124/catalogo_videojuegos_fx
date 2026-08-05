package ui;

import controllers.ControllerDesarrollador;
import controllers.ControllerInicio;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Esta clase representa el menú desde el que se gestionan todas las acciones CRUD
 * que se puede realizar con las desarrolladoras de videojuegos extiende MenuBase y hereda su estructura
 */

public class MenuDesarrollador extends MenuBase {

    // constructor de la clase

    public MenuDesarrollador(Stage primaryStage) {
        super(primaryStage);
    }

    public MenuDesarrollador(Stage primaryStage, ControllerDesarrollador controller) {
        super(primaryStage,controller);
    }


    @Override
    protected String getTitulo() {
        return "Menu Desarrolladores";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();


        // botones de las gestiones

        Button añadirGeneros = new Button("Añdadir desarrolladora");

        añadirGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button buscarGeneros = new Button("Buscar desarrolladoras");

        buscarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button actualizarGeneros = new Button("Actualizar desarrolladoras");

        actualizarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button borrarGeneros = new Button("Borrar desarrolladoras");

        borrarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        bloquePrincipal.getChildren().addAll(
                añadirGeneros,buscarGeneros,
                actualizarGeneros,borrarGeneros);

        return bloquePrincipal;
    }


}
