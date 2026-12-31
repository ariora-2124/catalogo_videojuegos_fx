package model;

import java.time.LocalDateTime;

/**
 * Esta clase representa un juego dentro de la colección de un usuario,
 * con sus datos personales (estado, valoración, horas y comentario)
 * Corresponde a la tabla coleccion de la bbdd
 */

public class Coleccion {

    // Enum con los estados posibles de los juegos

    public enum Estado {
        PENDIENTE, JUGANDO, TERMINADO, ABANDONADO
    }

    // variables de la clase

    private int idColeccion;
    private int idUsuario;
    private int idJuego;
    private int idPlataforma;
    private Estado estado;
    private Double valoracion; // es Double para admitir los nulos
    private int horasJugadas;
    private String comentario;
    private LocalDateTime fechaAnadido;

    // constructor sin parametros

    public Coleccion () {

        this.estado = Estado.PENDIENTE;

    }

    // constructor para añadir un juego el id y la fecha los pone la bbdd

    public Coleccion (int idUsuario, int idJuego, int idPlataforma) {

        // this() llama al constructor de arriba y pone el estado
        this();
        setIdUsuario(idUsuario);
        setIdJuego(idJuego);
        setIdPlataforma(idPlataforma);

    }

    // constructor completo para los datos que se leen de la bbdd

    public Coleccion (int idColeccion, int idUsuario, int idJuego, int idPlataforma,
                      Estado estado, Double valoracion, int horasJugadas,
                      String comentario, LocalDateTime fechaAnadido) {

        setIdColeccion(idColeccion);
        setIdUsuario(idUsuario);
        setIdJuego(idJuego);
        setIdPlataforma(idPlataforma);
        setEstado(estado);
        setValoracion(valoracion);
        setHorasJugadas(horasJugadas);
        setComentario(comentario);
        setFechaAnadido(fechaAnadido);

    }

    // getters y setters

    public int getIdColeccion() {
        return idColeccion;
    }

    public void setIdColeccion(int idColeccion) {
        this.idColeccion = idColeccion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(int idJuego) {
        this.idJuego = idJuego;
    }

    public int getIdPlataforma() {
        return idPlataforma;
    }

    public void setIdPlataforma(int idPlataforma) {
        this.idPlataforma = idPlataforma;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Double getValoracion() {
        return valoracion;
    }

    public void setValoracion(Double valoracion) {
        this.valoracion = valoracion;
    }

    public int getHorasJugadas() {
        return horasJugadas;
    }

    public void setHorasJugadas(int horasJugadas) {
        this.horasJugadas = horasJugadas;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFechaAnadido() {
        return fechaAnadido;
    }

    public void setFechaAnadido(LocalDateTime fechaAnadido) {
        this.fechaAnadido = fechaAnadido;
    }

    // toString de Coleccion

    @Override
    public String toString() {
        return "Coleccion{" +
                "idColeccion=" + idColeccion +
                ", idUsuario=" + idUsuario +
                ", idJuego=" + idJuego +
                ", idPlataforma=" + idPlataforma +
                ", estado=" + estado +
                ", valoracion=" + valoracion +
                ", horasJugadas=" + horasJugadas +
                ", comentario='" + comentario + '\'' +
                ", fechaAnadido=" + fechaAnadido +
                '}';
    }
}
