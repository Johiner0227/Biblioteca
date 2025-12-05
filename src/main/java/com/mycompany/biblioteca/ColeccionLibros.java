package com.mycompany.biblioteca;

import java.util.ArrayList;
import java.util.List;
import com.mycompany.biblioteca.Autor; 
import com.mycompany.biblioteca.Libro;  

public class ColeccionLibros {

    private List<Autor> autores;
    private List<Libro> libros;

    public ColeccionLibros() {
        autores = new ArrayList<>();
        libros = new ArrayList<>();
    }

    public void agregarAutor(Autor autor) {
        autores.add(autor);
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public List<Libro> buscarLibrosPorAutor(String nombreAutor) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getAutor().getNombre().equalsIgnoreCase(nombreAutor)) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> buscarLibrosPorGenero(String genero) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getGenero().equalsIgnoreCase(genero)) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    // ================================================
    //   DATOS DE EJEMPLO AUTOMÁTICOS (IMPORTANTE)
    // ================================================
    public void cargarDatosEjemplo() {

        // Autores ficticios
        Autor a1 = new Autor("Gabriel García Márquez", "1927-03-06", "Colombia", false);
        Autor a2 = new Autor("Julio Cortázar", "1914-08-26", "Argentina", false);
        Autor a3 = new Autor("Isabel Allende", "1942-08-02", "Chile", true);
        Autor a4 = new Autor("Stephen King", "1947-09-21", "Estados Unidos", true);
        Autor a5 = new Autor("Haruki Murakami", "1949-01-12", "Japón", true);
        Autor a6 = new Autor("Mario Vargas Llosa", "1936-03-28", "Perú", true);

        agregarAutor(a1);
        agregarAutor(a2);
        agregarAutor(a3);
        agregarAutor(a4);
        agregarAutor(a5);
        agregarAutor(a6);

        agregarLibro(new Libro("Cien Años de Soledad", "Realismo Mágico", 1967, a1));
        agregarLibro(new Libro("El Amor en los Tiempos del Cólera", "Romance", 1985, a1));

        agregarLibro(new Libro("Rayuela", "Ficción", 1963, a2));

        agregarLibro(new Libro("La Casa de los Espíritus", "Realismo Mágico", 1982, a3));

        agregarLibro(new Libro("It", "Terror", 1986, a4));
        agregarLibro(new Libro("El Resplandor", "Terror", 1977, a4));

        agregarLibro(new Libro("Kafka en la Orilla", "Fantasía", 2002, a5));

        agregarLibro(new Libro("La Ciudad y los Perros", "Drama", 1963, a6));
    }
}
