package ui;

import controllers.ControllerInicio;
import controllers.ControllerJuego;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Esta clase representa el menú desde el que se gestionan todas las acciones CRUD
 * que se puede realizar con los juegos de videojuegos extiende MenuBase y hereda su estructura
 */

public class MenuJuego extends MenuBase {

    // variable stage de la clase

    public Stage stage;

    // constructor de la clase

    public MenuJuego (Stage primaryStage) {
        super(primaryStage);
    }

    public MenuJuego (Stage primaryStage, ControllerJuego controller) {
        super(primaryStage, controller);
    }


    @Override
    protected String getTitulo() {
        return "Menu juegos";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();


        // botones de las gestiones

        Button añadirGeneros = new Button("Añdadir juegos");

        añadirGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button buscarGeneros = new Button("Buscar juegos");

        buscarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button actualizarGeneros = new Button("Actualizar juegos");

        actualizarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button borrarGeneros = new Button("Borrar juegos");

        borrarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        bloquePrincipal.getChildren().addAll(
                añadirGeneros,buscarGeneros,
                actualizarGeneros,borrarGeneros);

        return bloquePrincipal;
    }


}
