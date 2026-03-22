package com.example.bibliotecaduoc.service;
import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.guardar(libro);
    }

    public Libro getLibroId(int id) {
        return libroRepository.buscarPorId(id);
    }


    public Libro getLibroIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }


    public Libro updateLibro(Libro libro) {
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id) {
        libroRepository.eliminar(id);
        return "producto eliminado";
    }

    /*
    public int totalLibros() {
        return libroRepository.obtenerLibros().size();
    }*/

    public int totalLibrosV2() {
        return libroRepository.totalLibros();
    }

    public int totalLibrosPerYear(int anio) {
        return libroRepository.totalLibrosPorAnio(anio);
    }

    public List<Libro> totalLibrosPerAuthor(String autor) {
        return libroRepository.totalLibrosPorAutor(autor);
    }

    public Libro getOldestLibro() {
        return libroRepository.buscarLibroAscendente().getFirst();
    }
    public Libro getNewestLibro(){
        return libroRepository.buscarLibroAscendente().getLast();
    }

    public List<Libro> totalLibrosOrderByDate() {
        return libroRepository.buscarLibroAscendente();
    }
}
