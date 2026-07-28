package clases;

/**
 * Esta clase representa a una plataforma en la que se puede jugar (PC, Nintendo Switch 2, etc)
 * Corresponde a la tabla plataformas de la bbdd
 */

public class Plataforma {

    // variables de la clase

    private int idPlataforma;
    private String nombrePlataforma;

    // constructores con y sin parametros

    public Plataforma () {

    }

    public Plataforma (int idPlataforma, String nombrePlataforma) {
        setIdPlataforma(idPlataforma);
        setNombrePlataforma(nombrePlataforma);
    }

    // getters y setters

    public int getIdPlataforma() {
        return idPlataforma;
    }

    public void setIdPlataforma(int idPlataforma) {
        this.idPlataforma = idPlataforma;
    }

    public String getNombrePlataforma() {
        return nombrePlataforma;
    }

    public void setNombrePlataforma(String nombrePlataforma) {
        this.nombrePlataforma = nombrePlataforma;
    }

    // toString de Plataforma actualmente generado con el IDE

    @Override
    public String toString() {
        return "Plataforma{" +
                "idPlataforma=" + idPlataforma +
                ", nombrePlataforma='" + nombrePlataforma + '\'' +
                '}';
    }
}
