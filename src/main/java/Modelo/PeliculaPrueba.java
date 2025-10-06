package Modelo;

// Pelicula.java

import javax.swing.table.DefaultTableModel;

public class PeliculaPrueba {

    static void setModel(DefaultTableModel modeloTabla) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private String titulo;
    private String director;
    private int año;

    public PeliculaPrueba(String titulo, String director, int año) {
        this.titulo = titulo;
        this.director = director;
        this.año = año;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }
}