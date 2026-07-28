package menu;

import bd.dao.DesarrolladoraDAO;
import bd.dao.GeneroDAO;
import bd.dao.JuegoDAO;
import bd.dao.PlataformaDAO;
import clases.Desarrolladora;
import clases.Genero;
import clases.Juego;
import clases.Plataforma;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Esta clase se encarga de agrupar todas las operaciones del CRUD
 * de cada clase para ser utilizada en la clase menú
 */

public class Gestor {

    // variables de la clase

    private JuegoDAO accesoJuego;
    private GeneroDAO accesoGenero;
    private PlataformaDAO accesoPlataforma;
    private DesarrolladoraDAO accesoDesarrolladora;

    // constructor de la clase

    public Gestor() {
        this.accesoJuego = new JuegoDAO();
        this.accesoGenero = new GeneroDAO();
        this.accesoPlataforma = new PlataformaDAO();
        this.accesoDesarrolladora = new DesarrolladoraDAO();
    }

    // metodos CRUD de GENERO

    public void añadirGeneros(Genero g) throws SQLException {
        accesoGenero.insertar(g);
    }

    public ArrayList<Genero> listarGeneros() throws SQLException {
        return accesoGenero.buscarTodos();
    }

    public void actualizarGeneros(Genero g) throws SQLException {
        accesoGenero.actualizar(g);
    }

    public void borrarGeneros(Genero g) throws SQLException {
        accesoGenero.borrar(g);
    }


    // Metodos CRUD de Plataforma

    public void añadirPlataformas(Plataforma p) throws SQLException {
        accesoPlataforma.insertar(p);
    }

    public ArrayList<Plataforma> listarPlataformas() throws SQLException {
        return accesoPlataforma.buscarTodos();
    }

    public void actualizarPlataformas(Plataforma p) throws SQLException {
        accesoPlataforma.actualizar(p);
    }

    public void borrarPlataformas(Plataforma p) throws SQLException {
        accesoPlataforma.borrar(p);
    }

    // metodos CRUD de Desarrolladora

    public void añadirDesarrolladoras(Desarrolladora d) throws SQLException {
        accesoDesarrolladora.insertar(d);
    }

    public ArrayList<Desarrolladora> listarDesarrolladoras() throws SQLException {
        return accesoDesarrolladora.buscarTodos();
    }

    public void actualizarDesarrolladoras(Desarrolladora d) throws SQLException {
        accesoDesarrolladora.actualizar(d);
    }

    public void borrarDesarrolladoras(Desarrolladora d) throws SQLException {
        accesoDesarrolladora.borrar(d);
    }

    // metodos CRUD de Juego

    public void añadirJuegos(Juego j) throws SQLException {
        accesoJuego.insertar(j);
    }

    public ArrayList<Juego> listarJuegos() throws SQLException {
        return accesoJuego.buscarTodos();
    }

    public void actualizarJuegos(Juego j) throws SQLException {
        accesoJuego.actualizar(j);
    }

    public void borrarJuegos(Juego j) throws SQLException {
        accesoJuego.borrar(j);
    }

    // Metodos Extra de Juego

    public void insertarGeneroJuego(Juego j, Genero g) throws SQLException {
        accesoJuego.insertarGenero(j, g);
    }

    public void insertarPlataformaJuego(Juego j, Plataforma p) throws SQLException {
        accesoJuego.insertarPlataforma(j, p);
    }

    public ArrayList<Genero> buscarGeneroJuego(Juego j) throws SQLException {
        return accesoJuego.buscarGeneroJuegos(j);
    }

    public ArrayList<Plataforma> buscarPlataformaJuego(Juego j) throws SQLException {
        return accesoJuego.buscarPlataformasJuegos(j);
    }

}
