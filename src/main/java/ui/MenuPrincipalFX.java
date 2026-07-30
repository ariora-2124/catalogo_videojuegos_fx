package ui;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Esta clase se encarga de lanzar la ventana de JavaFx entiende Application
 * actualmente contiene todo el codigo de las ventanas del programa
 * lo que hace que leerla provoque varias enfermedades, además estoy aprendiendo sobre la marcha con los
 * ejemplos de https://fxdocs.github.io/docs/html5/ asi que sale lo que sale
 */

public class MenuPrincipalFX extends Application {

    private Stage stage; // variable stage general de la clase

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.stage = primaryStage;
        primaryStage.setScene(new Scene(menuPrincipal(), Color.GRAY));
        primaryStage.setMaximized(true);
        primaryStage.setTitle("Catalogo Videojuegos FX");
        primaryStage.show();

    }

    private Parent menuPrincipal () {

        // VBox que envuelve el stage

        VBox principal = new VBox();
        principal.setStyle("-fx-border-color: blue; -fx-border-width: 3"); // bordes


        // HBox para el título

        HBox tituloPrincipal = new HBox();

        tituloPrincipal.setPadding(new Insets(15, 15,15, 15)); // añade paddings
        tituloPrincipal.setSpacing(10); // añade espacios entre elementos
        tituloPrincipal.setAlignment(Pos.TOP_CENTER); // alineacion de los elementos
        tituloPrincipal.setStyle("-fx-border-color: red; -fx-border-width: 3");
        tituloPrincipal.setBackground(Background.fill(Color.BEIGE));

        Text titulo = new Text("Menu principal");


        // HBox los botones a las gestiones

        HBox bloquePrincipal = new HBox();

        bloquePrincipal.setStyle("-fx-border-width: 3; -fx-border-color: green");
        bloquePrincipal.setAlignment(Pos.CENTER);
        bloquePrincipal.setSpacing(20);
        bloquePrincipal.setPadding(new Insets(25, 25, 25, 25));
        bloquePrincipal.setBackground(Background.fill(Color.PURPLE));



        // botones de las gestiones

        Button gestionarJuegos = new Button("Gestionar juegos");

        gestionarJuegos.setOnAction(e -> {
            stage.setScene(new Scene(menuGeneros()));
        });

        Button gestionarPlataformas = new Button("Gestionar plataformas");

        gestionarPlataformas.setOnAction(e -> {
            stage.setScene(new Scene(menuGeneros()));
        });

        Button gestionarGeneros = new Button("Gestionar generos");

        gestionarGeneros.setOnAction(e -> {
            stage.setScene(new Scene(menuGeneros()));
        });

        Button gestionarDesarrolladores = new Button("Gestionar desarrolladores");

        gestionarDesarrolladores.setOnAction(e -> {
            stage.setScene(new Scene(menuGeneros()));
        });


        // HBox para el bloque salir

        HBox salir = new HBox();

        salir.setStyle("-fx-border-color: yellow; -fx-border-width: 3");
        salir.setAlignment(Pos.CENTER);
        salir.setPadding(new Insets(25, 25, 25, 25));
        salir.setBackground(Background.fill(Color.BLACK));



        Button salirPrograma = new Button("Salir");

        salirPrograma.setOnAction(e -> Platform.exit()); // Finaliza el programa


        // los bloques llaman a sus hijos

        tituloPrincipal.getChildren().addAll(titulo);
        bloquePrincipal.getChildren().addAll(gestionarJuegos,gestionarPlataformas,gestionarDesarrolladores,gestionarGeneros);
        salir.getChildren().addAll(salirPrograma);
        principal.getChildren().addAll(tituloPrincipal, bloquePrincipal,salir);

        return principal;

    }


    private Parent menuGeneros () {

        HBox caja2 = new HBox();
        caja2.setPadding(new Insets(15, 15,15, 15));
        caja2.setBackground(Background.fill(Paint.valueOf("#000")));
        caja2.setSpacing(10);

        Text test = new Text(""" 
                    ##### Opciones Generos #####
                    
                    1. Gestionar genero
                    
                    """);

        test.setFill(Color.RED);


        caja2.getChildren().addAll(test);

        return caja2;
    }

}
