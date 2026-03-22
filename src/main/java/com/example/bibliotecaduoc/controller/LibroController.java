package com.example.bibliotecaduoc.controller;
import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.getLibros();
    }

    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro) {
        return libroService.saveLibro(libro);
    }

    @GetMapping("/{id}")
    public Libro buscarLibro(@PathVariable int id){
        return libroService.getLibroId(id);
    }


    @GetMapping("/isbn/{isbn}")
    public Libro buscarLibroV2(@PathVariable String isbn) {
        return libroService.getLibroIsbn(isbn);
    }


    @PutMapping("{id}")
    public Libro actualizar(@PathVariable int id, @RequestBody Libro libro) {
        // el id lo usaremos mas adelante
        return libroService.updateLibro(libro);
    }

    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable int id) {
        return libroService.deleteLibro(id);
    }

    @GetMapping("/total")
    public int totalLibrosV2() {
        return libroService.totalLibrosV2();
    }

    @GetMapping("/total/{anio}")
    public int totalLibrosPorAnio(@PathVariable int anio){
        return libroService.totalLibrosPerYear(anio);
    }

    @GetMapping("/total/autor/{autor}")
    public List<Libro> totalLibrosPorAutor(@PathVariable String autor) {
        return libroService.totalLibrosPerAuthor(autor);
    }

    @GetMapping("/viejo")
    public Libro buscarLibroMasAntiguo() {
        return libroService.getOldestLibro();
    }

    @GetMapping("/nuevo")
    public Libro buscarLibroMasNuevo() {
        return libroService.getNewestLibro();
    }

    @GetMapping("/total/asc")
    public List<Libro> totalLibrosAscendente() {
        return libroService.totalLibrosOrderByDate();
    }
}
