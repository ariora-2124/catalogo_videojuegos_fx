package clases;

/**
 * Esta clase representa a una desarrolladora de videojuegos (Game Freak, Front Software, etc)
 * Corresponde a la tabla desarrolladora de la bbdd
 */

public class Desarrolladora {

    // variables de la clase

    private int idDesarrolladora;
    private String nombreDesarrolladora;

    // constructores con y sin parametros

    public Desarrolladora() {

    }

    public Desarrolladora(int idDesarrolladora, String nombreDesarrolladora) {
        setIdDesarrolladora(idDesarrolladora);
        setNombreDesarrolladora(nombreDesarrolladora);
    }

    // getters y setters

    public int getIdDesarrolladora() {
        return idDesarrolladora;
    }

    public void setIdDesarrolladora(int idDesarrolladora) {
        this.idDesarrolladora = idDesarrolladora;
    }

    public String getNombreDesarrolladora() {
        return nombreDesarrolladora;
    }

    public void setNombreDesarrolladora(String nombreDesarrolladora) {
        this.nombreDesarrolladora = nombreDesarrolladora;
    }

    // toString de desarrolladora actualmente generado con el IDE

    @Override
    public String toString() {
        return "Desarrolladora{" +
                "idDesarrolladora=" + idDesarrolladora +
                ", nombreDesarrolladora='" + nombreDesarrolladora + '\'' +
                '}';
    }
}
