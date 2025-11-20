package modelo;

/**
 * Modelo para la tabla compania_desarrolladora
 * Autor: Catherine Godoy
 */
public class CompaniaDesarrolladora {

    private int idCompania;   // id_compania
    private String nombre;    // nombre
    private String pais;      // pais

    public CompaniaDesarrolladora() {
    }

    public CompaniaDesarrolladora(int idCompania, String nombre, String pais) {
        this.idCompania = idCompania;
        this.nombre = nombre;
        this.pais = pais;
    }

    // Constructor para insertar (sin ID)
    public CompaniaDesarrolladora(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }

    public int getIdCompania() {
        return idCompania;
    }

    public void setIdCompania(int idCompania) {
        this.idCompania = idCompania;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return "CompaniaDesarrolladora{" + 
               "idCompania=" + idCompania + 
               ", nombre=" + nombre + 
               ", pais=" + pais + '}';
    }
}