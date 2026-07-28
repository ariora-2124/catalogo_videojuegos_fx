package clases;

/**
 * Esta clase representa a Genero de videojuegos (RPG, Shooter, etc)
 * Corresponde a la tabla generos de la bbdd
 */

public class Genero {

    // variables de la clase

    private int idGenero;
    private String nombreGenero;

    // constructores con y sin parametros

    public Genero () {

    }

    public Genero (int idGenero, String nombreGenero) {
        setIdGenero(idGenero);
        setNombreGenero(nombreGenero);

    }

    // getters y setters

    public int getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero;
    }

    public String getNombreGenero() {
        return nombreGenero;
    }

    public void setNombreGenero(String nombreGenero) {
        this.nombreGenero = nombreGenero;
    }

    // toString de Genero actualmente generado con el IDE

    @Override
    public String toString() {
        return "Genero{" +
                "idGenero=" + idGenero +
                ", nombreGenero='" + nombreGenero + '\'' +
                '}';
    }
}
