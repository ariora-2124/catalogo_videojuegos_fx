package menu;

import clases.Desarrolladora;
import clases.Genero;
import clases.Juego;
import clases.Plataforma;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Esta clase engloba el menú principal y los submenús de cada clase
 * y da las opciones disponibles de cada clase para realizar operaciones CRUD con cada una
 */

public class Menu {

    /*
    variables de la clase
    canner para recibir datos del usuario
    gestor para llamar a los métodos CRUD desde 1 dolo objeto
    salir para finalizar el swicth
    */

    private Scanner scanner;
    private Gestor gestor;
    private boolean salir = false;

    // constructor de la clase

    public Menu(Gestor gestor) {
        this.scanner = new Scanner(System.in);
        this.gestor = gestor;
    }

    // metodo para el menú principal

    public void menuPrincipal() throws SQLException {

        int contador = 0;

        while (!salir) {

            System.out.println("""
                    
                    ##### Opciones Menú #####
                    
                    1. Gestionar juegos
                    2. Gestionar géneros
                    3. Gestionar plataformas
                    4. Gestionar desarrolladoras
                    0. Salir
                    
                    Seleccione una opción:
                    
                    """);

            contador = Integer.parseInt(scanner.nextLine());


            switch (contador) {

            /*
             Nota: Añadimos {} en cada case del switch,
             pues sin ellos el scope es general de
             todo el switch y afectaría a las variables
            */

                // Gestionar juegos
                case 1: {
                    menuJuegos();
                    break;
                }

                // Gestionar generos
                case 2: {
                    menuGeneros();
                    break;
                }

                // Gestionar plataformas
                case 3: {
                    menuPlataformas();
                    break;
                }

                // Gestionar desarrolladoras
                case 4: {
                    menuDesarrolladoras();
                    break;
                }

                // salir del programa
                case 0: {
                    System.out.println("Saliendo");
                    scanner.close();
                    salir = true;
                    break;
                }

                // opción default
                default: {
                    System.out.println("Opción inválida");
                    break;
                }

            }

        }

    }

    // metodo menu para los generos

    public void menuGeneros() throws  SQLException {

        int contador = 0;
        boolean volver = false;  // los submenus tienen esta variable para volver al menú principal y salir de su while

        while (!salir && !volver) {

            System.out.println("""
                    
                    ##### Opciones Menú Generos #####
                    
                        1. Añadir género
                        2. Listar géneros
                        3. Actualizar género
                        4. Eliminar género
                        5. Volver al menú principal
                        0. Salir del programa
                    
                    Seleccione una opción:
                    
                    """);

            contador = Integer.parseInt(scanner.nextLine());

            switch (contador) {

                // añadir genero
                case 1: {

                    try {
                        System.out.println("Introduce el nombre del género: ");
                        String nombreGenero = scanner.nextLine();

                        gestor.añadirGeneros(new Genero(0, nombreGenero));
                        System.out.println("Se insertó el género " + nombreGenero);

                    } catch (SQLException e) {
                        System.out.println("Falló la inserción del género");
                        throw new RuntimeException(e);
                    }
                    break;
                }

                // buscar genero
                case 2: {

                    try {
                        System.out.println(gestor.listarGeneros());

                    } catch (SQLException e) {
                        System.out.println("Falló la búsqueda de generos");
                        throw new RuntimeException(e);
                    }
                    break;
                }

                // actualizar genero
                case 3: {

                    try {

                        System.out.println("Introduce el ID del género que desea actualizar");
                        int idGenero = Integer.parseInt(scanner.nextLine());

                        System.out.println("¿Cuál será su nuevo nombre?");
                        String nuevoNombreGenero = scanner.nextLine();

                        gestor.actualizarGeneros(new Genero(idGenero, nuevoNombreGenero));

                        System.out.println("""
                                El nombre del género con ID %d se actualizó a '%s'
                                """.formatted(idGenero, nuevoNombreGenero));

                    } catch (SQLException e) {
                        System.out.println("Falló la actualización del genero");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // borrar genero
                case 4: {

                    try {

                        System.out.println("Introduce el ID del género a borrar");
                        int idGenero = Integer.parseInt(scanner.nextLine());

                        gestor.borrarGeneros(new Genero(idGenero, ""));
                        System.out.println("Se borró el género con ID: " + idGenero);

                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // volver al menu principal
                case 5: {

                    System.out.println("Volviendo al menú principal");
                    volver = true;
                    break;

                }

                // salir del programa
                case 0: {
                    System.out.println("Saliendo");
                    salir = true;
                    scanner.close();
                    break;
                }

                // opcion default
                default: {
                    System.out.println("Opción inválida");
                    break;
                }

            }

        }

    }


    // metodo para el menú de plataformas

    public void menuPlataformas() throws SQLException {

        int contador = 0;
        boolean volver = false;

        while (!salir && !volver) {

            System.out.println("""
                    ##### Opciones Menú Plataformas #####
                    
                        1. Añadir plataforma
                        2. Listar plataformas
                        3. Actualizar plataforma
                        4. Eliminar plataforma
                        5. Volver al menú principal
                        0. Salir del programa
                    
                    Seleccione una opción:
                    """);

            contador = Integer.parseInt(scanner.nextLine());

            switch (contador) {

                // añadir plataforma
                case 1: {

                    try {
                        System.out.println("Introduce el nombre de la plataforma: ");
                        String nombrePlataforma = scanner.nextLine();

                        gestor.añadirPlataformas(new Plataforma(0, nombrePlataforma));
                        System.out.println("Se insertó la plataforma " + nombrePlataforma);

                    } catch (SQLException e) {

                        System.out.println("Error al insertar plataforma");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // buscar plataforma
                case 2: {

                    try {
                        System.out.println(gestor.listarPlataformas());
                    } catch (SQLException e) {

                        System.out.println("Falló la búsqueda de plataformas");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // actualizar plataforma
                case 3: {

                    try {

                        System.out.println("Introduce el ID de la plataforma que desea actualizar");
                        int idPlataforma = Integer.parseInt(scanner.nextLine());

                        System.out.println("¿Cuál será su nuevo nombre?");
                        String nuevoNombrePlataforma = scanner.nextLine();

                        gestor.actualizarPlataformas(new Plataforma(idPlataforma, nuevoNombrePlataforma));

                        System.out.println("""
                                El nombre de la plataforma con ID %d se actualizó a '%s'
                                """.formatted(idPlataforma, nuevoNombrePlataforma));

                    } catch (SQLException e) {
                        System.out.println("Error al actualizar plataforma");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // borrar plataforma
                case 4: {

                    try {

                        System.out.println("Introduce el ID de la plataforma a borrar");
                        int idPlataforma = Integer.parseInt(scanner.nextLine());

                        gestor.borrarPlataformas(new Plataforma(idPlataforma, ""));
                        System.out.println("Se borró la plataforma con ID: " + idPlataforma);

                    } catch (SQLException e) {
                        System.out.println("Error al borrar plataforma");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // volver al menu principal
                case 5: {
                    System.out.println("Volviendo al menú principal");
                    volver = true;
                    break;
                }

                // salir del programa
                case 0: {
                    System.out.println("Saliendo");
                    salir = true;
                    scanner.close();
                    break;
                }

                // opción default
                default: {
                    System.out.println("Opción inválida");
                    break;
                }

            }

        }

    }


    // Metodo para el menú de Desarrolladoras

    public void menuDesarrolladoras() throws SQLException {

        int contador = 0;
        boolean volver = false;

        while (!salir && !volver) {

            System.out.println("""
                    ##### Opciones Menú Desarrolladoras #####
                    
                        1. Añadir desarrolladora
                        2. Listar desarrolladoras
                        3. Actualizar desarrolladora
                        4. Eliminar desarrolladora
                        5. Volver al menú principal
                        0. Salir del programa
                    
                    Seleccione una opción:
                    """);

            contador = Integer.parseInt(scanner.nextLine());

            switch (contador) {

                // añadir desarrolladora
                case 1: {

                    try {
                        System.out.println("Introduce el nombre de la desarrolladora: ");
                        String nombreDesarrolladora = scanner.nextLine();

                        gestor.añadirDesarrolladoras(new Desarrolladora(0, nombreDesarrolladora));
                        System.out.println("Se insertó la desarrolladora " + nombreDesarrolladora);

                    } catch (SQLException e) {

                        System.out.println("Error al insertar desarrolladora");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // buscar desarrolladora
                case 2: {

                    try {
                        System.out.println(gestor.listarDesarrolladoras());

                    } catch (SQLException e) {
                        System.out.println("Falló la búsqueda de desarrolladoras");
                        throw new RuntimeException(e);
                    }
                    break;
                }

                // actualizar desarrolladora
                case 3: {

                    try {

                        System.out.println("Introduce el ID de la desarrolladora que desea actualizar");
                        int idDesarrolladora = Integer.parseInt(scanner.nextLine());

                        System.out.println("¿Cuál será su nuevo nombre?");
                        String nuevoNombreDesarrolladora = scanner.nextLine();

                        gestor.actualizarDesarrolladoras(new Desarrolladora(idDesarrolladora, nuevoNombreDesarrolladora));

                        System.out.println("""
                                El nombre de la desarrolladora con ID %d se actualizó a '%s'
                                """.formatted(idDesarrolladora, nuevoNombreDesarrolladora));

                    } catch (SQLException e) {
                        System.out.println("Error al actualizar la desarrolladora");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // borrar desarrolladora
                case 4: {

                    try {

                        System.out.println("Introduce el ID de la desarrolladora a borrar");
                        int idDesarrolladora = Integer.parseInt(scanner.nextLine());

                        gestor.borrarDesarrolladoras(new Desarrolladora(idDesarrolladora, ""));
                        System.out.println("Se borró la desarrolladora con ID: " + idDesarrolladora);

                    } catch (SQLException e) {
                        System.out.println("Error al borrar la desarrolladora");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // volviendo al menu principal
                case 5: {
                    System.out.println("Volviendo al menú principal");
                    volver = true;
                    break;
                }

                // salir del programa
                case 0: {
                    System.out.println("Saliendo");
                    salir = true;
                    scanner.close();
                    break;
                }

                // opcion default
                default: {
                    System.out.println("Opción inválida");
                    break;
                }

            }

        }

    }


    // Metodo para el menú de Juegos

    public void menuJuegos() throws SQLException {

        int contador = 0;
        boolean volver = false;

        while (!salir && !volver) {

            System.out.println("""
                    ##### Opciones Menú Juegos #####
                    
                        1. Añadir juego
                        2. Listar juegos
                        3. Ver géneros de un juego
                        4. Ver plataformas de un juego
                        5. Actualizar juego
                        6. Eliminar juego
                        7. Añadir Géneros a juegos
                        8. Añadir Plataformas a juegos
                        9. Volver al menú principal
                        0. Salir del programa
                    
                    Seleccione una opción:
                    """);

            contador = Integer.parseInt(scanner.nextLine());

            switch (contador) {

                // insertar juego
                case 1: {

                    try {

                        System.out.println("Introduce el nombre del juego: ");
                        String nombreJuego = scanner.nextLine();

                        System.out.println("Introduce el nombre del director: ");
                        String nombrejuegoDirector = scanner.nextLine();

                        System.out.println("Introduce el precio del juego: ");
                        double precioJuego = Double.parseDouble(scanner.nextLine());

                        System.out.println("Introduce la web del juego: ");
                        String juegoWeb = scanner.nextLine();

                        System.out.println("¿El juego es multijugador? s o n");

                        Boolean multijugador = false;

                        if(scanner.nextLine().equals("s")) {
                            multijugador = true;
                        }

                        System.out.println("Introduce la descripción del juego: ");
                        String descripcionJuego = scanner.nextLine();

                        System.out.println("¿cuál es la nota en MetaCritic? ");
                        int notaMetacritic = Integer.parseInt(scanner.nextLine());

                        System.out.println("¿cuál es tu nota personal para este juego? ");
                        double notaPersonal = Double.parseDouble(scanner.nextLine());

                        System.out.println("Cuál es el id de la desarrolladora: ");
                        int idDesarrolladora = Integer.parseInt(scanner.nextLine());

                        gestor.añadirJuegos(new Juego(0, nombreJuego, nombrejuegoDirector,
                                precioJuego, juegoWeb,multijugador,descripcionJuego, notaMetacritic,
                                notaPersonal,idDesarrolladora, new ArrayList<Genero>(), new ArrayList<Plataforma>()));

                        System.out.println("Se insertó el juego " + nombreJuego);

                    } catch (SQLException e) {

                        System.out.println("Error al insertar juego");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // buscar juego
                case 2: {

                    try {
                        System.out.println(gestor.listarJuegos());
                    } catch (SQLException e) {

                        System.out.println("Falló la consulta de juegos");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // buscar generos del juego
                case 3: {

                    try {
                        System.out.println("Indica la ID del juego del cual quieres saber sus géneros");

                        int idJuego = Integer.parseInt(scanner.nextLine());

                        Juego j = new Juego(idJuego);
                        System.out.println(gestor.buscarGeneroJuego(j));

                    } catch (SQLException e) {
                        System.out.println("Falló la búsqueda de generos sobre ese juego");
                        throw new SQLException(e);
                    }

                    break;
                }

                // buscar plataformas del juego
                case 4: {

                    try {
                        System.out.println("Indica la ID del juego del cual quieres saber sus plataformas");

                        int idJuego = Integer.parseInt(scanner.nextLine());

                        Juego j = new Juego(idJuego);
                        System.out.println(gestor.buscarPlataformaJuego(j));

                    } catch (SQLException e) {
                        System.out.println("Falló la búsqueda de plataformas sobre ese juego");
                        throw new SQLException(e);
                    }

                    break;
                }

                // actualizar juego
                case 5: {

                    try {
                        System.out.println("ID del juego a actualizar: ");
                        int idJuego = Integer.parseInt(scanner.nextLine());

                        System.out.println("Introduce el nuevo nombre del juego: ");
                        String nombreJuego = scanner.nextLine();

                        System.out.println("Introduce el nuevo nombre del director: ");
                        String nombrejuegoDirector = scanner.nextLine();

                        System.out.println("Introduce el nuevo precio del juego: ");
                        double precioJuego = Double.parseDouble(scanner.nextLine());

                        System.out.println("Introduce la nueva web del juego: ");
                        String juegoWeb = scanner.nextLine();

                        System.out.println("¿El juego es multijugador? s o n");

                        Boolean multijugador = false;

                        if(scanner.nextLine().equals("s")) {
                            multijugador = true;
                        }

                        System.out.println("Introduce la nueva descripción del juego: ");
                        String descripcionJuego = scanner.nextLine();

                        System.out.println("¿Cuál es la nueva nota en MetaCritic? ");
                        int notaMetacritic = Integer.parseInt(scanner.nextLine());

                        System.out.println("¿Cuál es tu nueva nota personal para este juego? ");
                        double notaPersonal = Double.parseDouble(scanner.nextLine());

                        System.out.println("Cuál es el id de la desarrolladora: ");
                        int idDesarrolladora = Integer.parseInt(scanner.nextLine());

                        gestor.actualizarJuegos(new Juego(idJuego, nombreJuego, nombrejuegoDirector,
                                precioJuego, juegoWeb,multijugador,descripcionJuego, notaMetacritic,
                                notaPersonal,idDesarrolladora, new ArrayList<Genero>(), new ArrayList<Plataforma>()));

                        System.out.println("Se actualizó el juego " + nombreJuego);

                    } catch (SQLException e) {

                        System.out.println("Error al actualizar juego");
                        throw new RuntimeException(e);

                    }
                    break;
                }

                // borrar juego
                case 6: {

                    try {

                        System.out.println("Introduce el ID del juego a borrar");
                        int idJuego = Integer.parseInt(scanner.nextLine());

                        gestor.borrarJuegos(new Juego(idJuego));

                    } catch (SQLException e) {
                        System.out.println("Error al borrar el juego");
                        throw new RuntimeException(e);
                    }

                    break;
                }

                // insertar genero al juego
                case 7: {
                    try {

                        System.out.println("Introduzca ID del juego: ");
                        int idJuego = Integer.parseInt(scanner.nextLine());

                        System.out.println("Introduzca ID del genero: ");
                        int idGenero = Integer.parseInt(scanner.nextLine());

                        gestor.insertarGeneroJuego(
                                new Juego(idJuego),
                                new Genero(idGenero,""
                                ));

                        System.out.println("Insertado el genero a ese juego");

                    } catch (SQLException e) {
                        System.out.println("Error al insertar el género a ese juego");
                        throw new SQLException(e);
                    }

                    break;
                }

                // insertar plataforma al juego
                case 8: {
                    try {

                        System.out.println("Introduzca ID del juego: ");
                        int idJuego = Integer.parseInt(scanner.nextLine());

                        System.out.println("Introduzca ID de la plataforma");
                        int idPlataforma = Integer.parseInt(scanner.nextLine());

                        gestor.insertarPlataformaJuego(
                                new Juego(idJuego),
                                new Plataforma(idPlataforma,""
                                ));

                        System.out.println("Insertado la plataforma a ese juego");

                    } catch (SQLException e) {
                        System.out.println("Error al insertar la plataforma a ese juego");
                        throw new SQLException(e);
                    }

                    break;
                }

                // volviendo al menu principal
                case 9: {
                    System.out.println("Volviendo al menú principal");
                    volver = true;
                    break;
                }

                // saliendo del programa
                case 0: {
                    System.out.println("Saliendo");
                    salir = true;
                    scanner.close();
                    break;
                }

                // opcion default
                default: {
                    System.out.println("Opción inválida");
                    break;
                }

            }

        }

    }

}
