package modelo;

/**
 * Modelo para la tabla inventario
 * Autor: Catherine Godoy
 */
public class Inventario {
    
    private int idInventario;     // id_inventario
    private int idVideoJuego;     // id_video_juego (FK)
    private int cantidad;         // cantidad

    public Inventario() {
    }

    public Inventario(int idInventario, int idVideoJuego, int cantidad) {
        this.idInventario = idInventario;
        this.idVideoJuego = idVideoJuego;
        this.cantidad = cantidad;
    }

    // Constructor para insertar (sin ID)
    public Inventario(int idVideoJuego, int cantidad) {
        this.idVideoJuego = idVideoJuego;
        this.cantidad = cantidad;
    }

    public int getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(int idInventario) {
        this.idInventario = idInventario;
    }

    public int getIdVideoJuego() {
        return idVideoJuego;
    }

    public void setIdVideoJuego(int idVideoJuego) {
        this.idVideoJuego = idVideoJuego;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Inventario{" + 
               "idInventario=" + idInventario + 
               ", idVideoJuego=" + idVideoJuego + 
               ", cantidad=" + cantidad + '}';
    }
}