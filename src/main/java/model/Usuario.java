package model;

import java.time.LocalDateTime;

/**
 * Esta clase representa a un usuario de la aplicación tanto normal o administrador
 * va asociada a la tabla usuarios de la bbdd
 */

public class Usuario {

    // Enum con los roles de usuario disponibles

    public enum Rol {
        USUARIO, ADMIN
    }

    // variables de la clase
    // la pass y su respuesta se guardan siempre en un hash

    private int idUsuario;
    private String nombreUsuario;
    private String contrasenaHash;
    private String preguntaSeguridad;
    private String respuestaHash;
    private Rol rol;
    private boolean bloqueado;
    private LocalDateTime fechaAlta;

    // constructor sin parametros

    public Usuario () {

        this.rol = Rol.USUARIO;

    }

    // constructor para el registro id y fecha de alta añadidos por la bd

    public Usuario (String nombreUsuario, String contrasenaHash,
                    String preguntaSeguridad, String respuestaHash) {

        // this() llama al constructor de arriba, que pone el rol

        this();
        setNombreUsuario(nombreUsuario);
        setContrasenaHash(contrasenaHash);
        setPreguntaSeguridad(preguntaSeguridad);
        setRespuestaHash(respuestaHash);

    }

    // constructor completo para los usuarios que se leen de la bbdd

    public Usuario (int idUsuario, String nombreUsuario, String contrasenaHash,
                    String preguntaSeguridad, String respuestaHash,
                    Rol rol, boolean bloqueado, LocalDateTime fechaAlta) {

        setIdUsuario(idUsuario);
        setNombreUsuario(nombreUsuario);
        setContrasenaHash(contrasenaHash);
        setPreguntaSeguridad(preguntaSeguridad);
        setRespuestaHash(respuestaHash);
        setRol(rol);
        setBloqueado(bloqueado);
        setFechaAlta(fechaAlta);

    }

    // metodo para identificar si es administrador, se usará para mostrar/ocultar opciones

    public boolean esAdmin() {
        return rol == Rol.ADMIN;
    }

    // getters y setters

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public String getPreguntaSeguridad() {
        return preguntaSeguridad;
    }

    public void setPreguntaSeguridad(String preguntaSeguridad) {
        this.preguntaSeguridad = preguntaSeguridad;
    }

    public String getRespuestaHash() {
        return respuestaHash;
    }

    public void setRespuestaHash(String respuestaHash) {
        this.respuestaHash = respuestaHash;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public LocalDateTime getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDateTime fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    // toString de Usuario

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", rol=" + rol +
                ", bloqueado=" + bloqueado +
                ", fechaAlta=" + fechaAlta +
                '}';
    }
}
