package modelo;

import java.time.LocalDate;

public class VideoJuego {
    private int idVideoJuego;
    private String titulo;
    private String genero;
    private String plataforma;
    private LocalDate fechaLanzamiento;
    private int precio;
    private String compania;

    // Constructor para insertar (sin ID)
    public VideoJuego(String titulo, String genero, String plataforma, LocalDate fechaLanzamiento, int precio, String compania) {
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.fechaLanzamiento = fechaLanzamiento;
        this.precio = precio;
        this.compania = compania;
    }

    // Constructor completo (con ID)
    public VideoJuego(int idVideoJuego, String titulo, String genero, String plataforma, LocalDate fechaLanzamiento, int precio, String compania) {
        this.idVideoJuego = idVideoJuego;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.fechaLanzamiento = fechaLanzamiento;
        this.precio = precio;
        this.compania = compania;
    }

    // Getters y Setters
    public int getIdVideoJuego() { return idVideoJuego; }
    public void setIdVideoJuego(int idVideoJuego) { this.idVideoJuego = idVideoJuego; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }

    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }

    public String getCompania() { return compania; }
    public void setCompania(String compania) { this.compania = compania; }
}