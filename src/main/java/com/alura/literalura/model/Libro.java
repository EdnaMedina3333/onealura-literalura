package com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @ManyToOne
    private Autor autor;

    private String idioma;
    private Double numeroDeDescargas;

    public Libro() {}

    public Libro(DatosLibro datosLibro) {
        this.titulo = datosLibro.titulo();
        // Gutendex devuelve una lista de idiomas, tomamos el primero
        this.idioma = datosLibro.idiomas().get(0);
        this.numeroDeDescargas = datosLibro.numeroDeDescargas();
    }


    //GETTERS
    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public Double getNumeroDeDescargas() {
        return numeroDeDescargas;
    }


    //SETTERS
    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    //toString
    @Override
    public String toString() {
        return String.format("----- LIBRO -----\n" +
                        "Título: %s\n" +
                        "Autor: %s\n" +
                        "Idioma: %s\n" +
                        "Descargas: %.0f\n" +
                        "-----------------",
                titulo, (autor != null ? autor.getNombre() : "Desconocido"), idioma, numeroDeDescargas);
    }
}
