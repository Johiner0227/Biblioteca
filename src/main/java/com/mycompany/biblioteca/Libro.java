package com.mycompany.biblioteca;

public class Libro {

    private String titulo;
    private String genero;
    private int anioPublicacion;
    private Autor autor;

    public Libro(String titulo, String genero, int anioPublicacion, Autor autor) {
        this.titulo = titulo;
        this.genero = genero;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public Autor getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return titulo + " (" + anioPublicacion + ") - " + autor.getNombre();
    }
}
