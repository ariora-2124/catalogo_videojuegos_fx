package ui;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Esta clase es la clase que representa el menú inicial del programa
 * será la primera ventana que verá el usuario, desde ella se pueden ir
 * a las gestiones de los demás menús o salir del programa
 */

public class MenuInicio extends MenuBase {

    // variable stage de la clase

    public Stage stage;

    // constructor de la clase

    public MenuInicio(Stage primaryStage) {
        this.stage = primaryStage;
    }


    @Override
    protected String getTitulo() {
        return "Menu Inicio";
    }

    @Override
    protected Parent getContenido() {

        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();


        // botones de las gestiones

        Button gestionarJuegos = new Button("Gestionar juegos");

        gestionarJuegos.setOnAction(e -> {
            stage.setScene(new Scene(new MenuGenero(stage).build()));
        });

        Button gestionarPlataformas = new Button("Gestionar plataformas");

        gestionarPlataformas.setOnAction(e -> {
            stage.setScene(new Scene(new MenuGenero(stage).build()));
        });

        Button gestionarGeneros = new Button("Gestionar generos");

        gestionarGeneros.setOnAction(e -> {
            stage.setScene(new Scene(new MenuGenero(stage).build()));
        });

        Button gestionarDesarrolladores = new Button("Gestionar desarrolladores");

        gestionarDesarrolladores.setOnAction(e -> {
            stage.setScene(new Scene(new MenuGenero(stage).build()));
        });

        bloquePrincipal.getChildren().addAll(
                gestionarJuegos,gestionarGeneros,
                gestionarPlataformas,gestionarDesarrolladores);

        return bloquePrincipal;
    }

    @Override
    protected Parent getSalida() {
        Button salir = new Button("Salir");

        salir.setOnAction(e -> Platform.exit());

        return salir;
    }

}
