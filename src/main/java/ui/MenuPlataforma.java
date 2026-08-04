package ui;

import controllers.ControllerInicio;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Esta clase representa el menú desde el que se gestionan todas las acciones CRUD
 * que se puede realizar con las plataformas de videojuegos extiende MenuBase y hereda su estructura
 */

public class MenuPlataforma extends MenuBase {

    // variable stage de la clase

    public Stage stage;

    // constructor de la clase

    public MenuPlataforma(Stage primaryStage) {
        super(primaryStage);;
    }

    public MenuPlataforma(Stage primaryStage, ControllerInicio base) {
        super(primaryStage,base);
    }


    @Override
    protected String getTitulo() {
        return "Menu plataformas";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();


        // botones de las gestiones

        Button añadirGeneros = new Button("Añdadir plataforma");

        añadirGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button buscarGeneros = new Button("Buscar plataformas");

        buscarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button actualizarGeneros = new Button("Actualizar plataforma");

        actualizarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        Button borrarGeneros = new Button("Borrar plataforma");

        borrarGeneros.setOnAction(e -> {
            stage.setScene(new Scene( new StackPane()));
        });

        bloquePrincipal.getChildren().addAll(
                añadirGeneros,buscarGeneros,
                actualizarGeneros,borrarGeneros);

        return bloquePrincipal;
    }


}
