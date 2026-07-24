package clases;

import java.util.ArrayList;

/**
 * Esta clase representa a un juego (Pokémon Rojo, Fifa, etc)
 * Corresponde a la tabla juegos de la bbdd
 */

public class Juego {

    // variables de la clase

    private int idJuego;
    private String nombreJuego;
    private String nombreDirector;
    private double precio;
    private String fichaSteam;
    private boolean multijugador;
    private String descripcionJuego;
    private int notaMetacritic;
    private double notaPersonal;
    private int idDesarrolladora;

    // listas para los generos y plataformas

    private ArrayList<Genero> generos;
    private ArrayList<Plataforma> plataformas;

    // constructores con, sin parametros y solo ID.

    public Juego () {

        // inicializa las listas para que nunca sean null evitando posible NullPointer

        this.generos = new ArrayList<>();
        this.plataformas = new ArrayList<>();

    }

    public Juego (int idJuego) {

        setIdJuego(idJuego);

    }

    public Juego (int idJuego, String nombreJuego, String nombreDirector,
                  double precio, String fichaSteam, boolean multijugador,
                  String descripcionJuego, int notaMetacritic, double notaPersonal,
                  int idDesarrolladora, ArrayList<Genero> generos,ArrayList<Plataforma> plataformas) {

        setIdJuego(idJuego);
        setNombreJuego(nombreJuego);
        setNombreDirector(nombreDirector);
        setPrecio(precio);
        setFichaSteam(fichaSteam);
        setMultijugador(multijugador);
        setDescripcionJuego(descripcionJuego);
        setNotaMetacritic(notaMetacritic);
        setNotaPersonal(notaPersonal);
        setIdDesarrolladora(idDesarrolladora);

        setGeneros(generos);
        setPlataformas(plataformas);

    }

    // getters y setters

    public int getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(int idJuego) {
        this.idJuego = idJuego;
    }

    public String getNombreJuego() {
        return nombreJuego;
    }

    public void setNombreJuego(String nombreJuego) {
        this.nombreJuego = nombreJuego;
    }

    public String getNombreDirector() {
        return nombreDirector;
    }

    public void setNombreDirector(String nombreDirector) {
        this.nombreDirector = nombreDirector;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFichaSteam() {
        return fichaSteam;
    }

    public void setFichaSteam(String fichaSteam) {
        this.fichaSteam = fichaSteam;
    }

    public boolean isMultijugador() {
        return multijugador;
    }

    public void setMultijugador(boolean multijugador) {
        this.multijugador = multijugador;
    }

    public String getDescripcionJuego() {
        return descripcionJuego;
    }

    public void setDescripcionJuego(String descripcionJuego) {
        this.descripcionJuego = descripcionJuego;
    }

    public int getNotaMetacritic() {
        return notaMetacritic;
    }

    public void setNotaMetacritic(int notaMetacritic) {
        this.notaMetacritic = notaMetacritic;
    }

    public double getNotaPersonal() {
        return notaPersonal;
    }

    public void setNotaPersonal(double notaPersonal) {
        this.notaPersonal = notaPersonal;
    }

    public int getIdDesarrolladora() {
        return idDesarrolladora;
    }

    public void setIdDesarrolladora(int idDesarrolladora) {
        this.idDesarrolladora = idDesarrolladora;
    }

    public ArrayList<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(ArrayList<Genero> generos) {
        this.generos = generos;
    }

    public ArrayList<Plataforma> getPlataformas() {
        return plataformas;
    }

    public void setPlataformas(ArrayList<Plataforma> plataformas) {
        this.plataformas = plataformas;
    }

    // toString de Juegos actualmente generado con el IDE

    @Override
    public String toString() {
        return "Juego{" +
                "idJuego=" + idJuego +
                ", nombreJuego='" + nombreJuego + '\'' +
                ", nombreDirector='" + nombreDirector + '\'' +
                ", precio=" + precio +
                ", fichaSteam='" + fichaSteam + '\'' +
                ", multijugador=" + multijugador +
                ", descripcionJuego='" + descripcionJuego + '\'' +
                ", notaMetacritic=" + notaMetacritic +
                ", notaPersonal=" + notaPersonal +
                ", idDesarrolladora=" + idDesarrolladora +
                '}';
    }
}
