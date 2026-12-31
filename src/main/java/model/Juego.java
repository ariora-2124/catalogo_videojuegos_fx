package model;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Esta clase representa a un juego (Pokémon Rojo, Fifa, etc)
 * Corresponde a la tabla juegos de la bbdd
 */

public class Juego {

    // variables de la clase
    // los Integer son columnas que pueden estar vacias, un int no admite null

    private int idJuego;
    private Integer steamAppid;
    private String nombreJuego;
    private String descripcionJuego;
    private LocalDate fechaLanzamiento;
    private Integer notaMetacritic;
    private String rutaPortada;
    private Integer idDesarrolladora;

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

        // this() llama al constructor vacio y  que crea las listas
        this();
        setIdJuego(idJuego);

    }

    public Juego (int idJuego, Integer steamAppid, String nombreJuego,
                  String descripcionJuego, LocalDate fechaLanzamiento,
                  Integer notaMetacritic, String rutaPortada, Integer idDesarrolladora,
                  ArrayList<Genero> generos, ArrayList<Plataforma> plataformas) {

        setIdJuego(idJuego);
        setSteamAppid(steamAppid);
        setNombreJuego(nombreJuego);
        setDescripcionJuego(descripcionJuego);
        setFechaLanzamiento(fechaLanzamiento);
        setNotaMetacritic(notaMetacritic);
        setRutaPortada(rutaPortada);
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

    public Integer getSteamAppid() {
        return steamAppid;
    }

    public void setSteamAppid(Integer steamAppid) {
        this.steamAppid = steamAppid;
    }

    public String getNombreJuego() {
        return nombreJuego;
    }

    public void setNombreJuego(String nombreJuego) {
        this.nombreJuego = nombreJuego;
    }

    public String getDescripcionJuego() {
        return descripcionJuego;
    }

    public void setDescripcionJuego(String descripcionJuego) {
        this.descripcionJuego = descripcionJuego;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Integer getNotaMetacritic() {
        return notaMetacritic;
    }

    public void setNotaMetacritic(Integer notaMetacritic) {
        this.notaMetacritic = notaMetacritic;
    }

    public String getRutaPortada() {
        return rutaPortada;
    }

    public void setRutaPortada(String rutaPortada) {
        this.rutaPortada = rutaPortada;
    }

    public Integer getIdDesarrolladora() {
        return idDesarrolladora;
    }

    public void setIdDesarrolladora(Integer idDesarrolladora) {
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
                ", steamAppid=" + steamAppid +
                ", nombreJuego='" + nombreJuego + '\'' +
                ", descripcionJuego='" + descripcionJuego + '\'' +
                ", fechaLanzamiento=" + fechaLanzamiento +
                ", notaMetacritic=" + notaMetacritic +
                ", rutaPortada='" + rutaPortada + '\'' +
                ", idDesarrolladora=" + idDesarrolladora +
                '}';
    }
}
