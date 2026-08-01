package ui;

import controllers.ControllerBase;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Esta clase representa el menú desde el que se gestionan todas las acciones CRUD
 * que se puede realizar con los generos de videojuegos extiende MenuBase y hereda su estructura
 */

public class MenuGenero extends MenuBase {

    // variable stage de la clase

    public Stage stage;

    // constructor de la clase

    public MenuGenero(Stage primaryStage) {
        super(primaryStage);
    }

    public MenuGenero(Stage primaryStage, ControllerBase base) {
        super(primaryStage,base);
    }


    @Override
    protected String getTitulo() {
        return "Menu Generos";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();


        // botones de las gestiones

        Button añadirGeneros = new Button("Añdadir generos");

        añadirGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button buscarGeneros = new Button("Buscar generos");

        buscarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button actualizarGeneros = new Button("Actualizar generos");

        actualizarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button borrarGeneros = new Button("Borrar generos");

        borrarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        bloquePrincipal.getChildren().addAll(
                añadirGeneros,buscarGeneros,
                actualizarGeneros,borrarGeneros);

        return bloquePrincipal;
    }

}
