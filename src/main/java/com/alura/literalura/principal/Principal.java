package com.alura.literalura.principal;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import com.alura.literalura.service.ConsumoAPI;
import com.alura.literalura.service.ConvierteDatos;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private LibroRepository libroRepository;
    private AutorRepository autorRepository;


    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/?search=";

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ************************************************
                    1 - Buscar libro por título 
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    ************************************************
                    """;


            try {
                System.out.println(menu);
                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {
                    case 1:
                        buscarLibroWeb();
                        break;
                    case 2:
                        listarLibrosRegistrados();
                        break;
                    case 3:
                        listarAutoresRegistrados();
                        break;
                    case 4:
                        listarAutoresVivos();
                        break;
                    case 5:
                        listarLibrosPorIdioma();
                        break;
                    case 0:
                        System.out.println("Cerrando la aplicación...");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            } catch (InputMismatchException e) {
                System.out.println("¡Error! Debe ingresar un número");
                teclado.nextLine();
            }
        }
    }

    private DatosLibro getDatosLibro() {
        System.out.println("Ingrese el nombre del libro que desea buscar");
        var nombreLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + nombreLibro.replace(" ", "+"));
        Datos datos = conversor.obtenerDatos(json, Datos.class);

        if (datos.resultados() != null && !datos.resultados().isEmpty()) {
            return datos.resultados().get(0);
        } else {
            return null;
        }
    }

    private void buscarLibroWeb() {
        DatosLibro datos = getDatosLibro();

        if (datos != null) {
            // Verifica si el libro ya existe en la BD por título
            Optional<Libro> libroExistente = libroRepository.findByTituloContainsIgnoreCase(datos.titulo());

            if (libroExistente.isPresent()) {
                System.out.println("No se puederegistrar el mismo libro más de una vez");
            } else {
                // Si no existe, lo convertimos y guardamos
                try {
                    // Buscamos si el autor ya existe para no duplicarlo a él tampoco
                    DatosAutor datosAutor = datos.autor().get(0);
                    Autor autor = autorRepository.findByNombreContainsIgnoreCase(datosAutor.nombre())
                            .orElseGet(() -> autorRepository.save(new Autor(datosAutor)));

                    Libro nuevoLibro = new Libro(datos);
                    nuevoLibro.setAutor(autor); // Vinculamos el libro con su autor

                    libroRepository.save(nuevoLibro);
                    System.out.println("----- LIBRO REGISTRADO -----");
                    System.out.println(nuevoLibro);
                    System.out.println("----------------------------");
                } catch (Exception e) {
                    System.out.println("Error al guardar el libro: " + e.getMessage());
                }
            }
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    private void listarAutoresVivos() {
        System.out.println("Ingrese el año que desea consultar:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer

            List<Autor> autoresVivos = autorRepository.buscarAutoresVivosEnAnio(anio);

            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos en el año " + anio);
            } else {
                System.out.println("----- AUTORES VIVOS EN EL AÑO " + anio + " -----");
                autoresVivos.forEach(a -> {
                    System.out.println("Autor: " + a.getNombre());
                    System.out.println("Fecha de nacimiento: " + a.getFechaNacimiento());
                    System.out.println("Fecha de fallecimiento: " + a.getFechaFallecimiento());
                    System.out.println("Libros: " + a.getLibros().stream()
                            .map(Libro::getTitulo)
                            .toList());
                    System.out.println("-------------------------------------------");
                });
            }
        } catch (InputMismatchException e) {
            System.out.println("Por favor, ingrese un número de año válido.");
            teclado.nextLine();
        }
    }

    private void listarLibrosRegistrados() {
        List<Libro> libros = libroRepository.findAll();
        libros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(a -> {
            System.out.println("Autor: " + a.getNombre() +
                    " | Nacimiento: " + a.getFechaNacimiento() +
                    " | Fallecimiento: " + a.getFechaFallecimiento());
        });
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Ingrese el idioma para buscar los libros:");
        System.out.println("es - Español");
        System.out.println("en - Inglés");
        System.out.println("fr - Francés");
        System.out.println("pt - Portugués");
        var idioma = teclado.nextLine();

        List<Libro> librosPorIdioma = libroRepository.findByIdioma(idioma);
        if (librosPorIdioma.isEmpty()) {
            System.out.println("No hay libros registrados en ese idioma.");
        } else {
            librosPorIdioma.forEach(System.out::println);
        }
    }
}
