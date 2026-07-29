package ui;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Clase HolaMundo para lanzar mi primera ventana con JavaFX
 * He creado este código siguiendo los ejemplos de https://fxdocs.github.io/docs/html5/
 * A continuación comento el código con lo que creo que hace
 */
public class HolaMundo extends Application {

    // Creamos un contenedor de tipo Parent
    // devolvemos un layout StackPane, que aplita todos los elementos en vertical y centrados
    // Usamos el control text que muestra un texto simple por pantalla

    private Parent createContent () {
        return new StackPane(new Text(""" 
                    ##### Opciones Menú #####
                    
                    1. Gestionar juegos
                    2. Gestionar géneros
                    3. Gestionar plataformas
                    4. Gestionar desarrolladoras
                    0. Salir
                    
                    Seleccione una opción:"""));
    }

    // override del metodo start
    // tiene de forma un Stage y lanza Exception
    // usamos el objeto primaryStage y usamos el setter de Scene
    // creamos una nueva Scene y llamamos a createContent como parametro
    // despues el alto y el ancho de la escena
    // se le puede tambien añadir como parametro a Scene el color
    // con el metodo setMaximized pones la ventana a su maximo tamaño cuando se abre

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setScene(new Scene(createContent(), Color.GRAY));
        primaryStage.setMaximized(true);
        primaryStage.show();

    }



}
