### Notas sucias ###

En estas notas voy apuntando lo que voy aprendiendo de JavaFX para aprender bien los conceptos e interiorizarlo.

## ¿Qué es? ##

Es un framework de java para interfaces gráficas.

## ¿Como funciona? ##

Tiene un sistema llamado Scene Graph que funciona de forma similar al DOM en HTML.

Stage
    -> Scene
        -> VBOX (Contenedor)
            -> Label
            -> TableView
            -> Hbox
                -Button(Añadir)
                -Button(Editar)
                -Button(Borrar)

## Layouts ##

Los layouts son contenedores que organizan los elementos de la pantalla, hay varios:

# Básicos #

VBOX: vertical, uno encima de otro.
HBOX: horizonatal uno al lado de otro.
StackPane: apilados todos en vertical, pero centrados.

# Estructurales #

BorderPane: 5 zonas fijas, siguiendo una estructura de top->left/center/right->bottom.
GridPane: Cuadricula de filas y columnas.
FlowPane: Todos en fila con salto de linea cuando no cabe en pantalla.
TilePane: Igual que FlowPane, pero cada elemento ocupa el mismo tamaño.

# Avanzados #

AnchorPane: Permite posicionar cada elemento con distancias fijas a los bordes.
SplitPane: Divide la pantalla en paneles redimensionables con un separador.
ScrollPane: Le añade scroll a cualquier contenedor que no cabe en pantalla.
TabPane: Permite poner pestañas.

## Controles ##

Son los elementos con los que puede intereactuar un usuario, vamos lo que sale por la pantalla.

- Label: Sirve para mostrar textos estáticos.
- TextField: Campo texto de 1 sola linea.
- TextArea: Campo texto de varias lineas.
- Button: Pues un botón.
- TableView: Tabla con filas y columnas.
- ComboBox: Lista desplegable.
- CheckBox: Casilla para verificar.

Hay bastantes más, pero los iré aprendiendo.

## Funcionamiento ##

JavaFX funciona con eventos, por ejemplo cuando un usuario hace click en un botón, eso genera un evento y hay que programar qué pasa cuando ocurre eso. Para ello, hay que usar los lambdas y actualmente no sé usar lambdas, así que me lo voy a pasar de puta madre.

# Construcción de la UI #

JavaFX se puede construir tanto por código, como usando FXML para usar XML para definir la estructura. Voy a empezar programando por código y cuando me vea way, cambio a FXML.