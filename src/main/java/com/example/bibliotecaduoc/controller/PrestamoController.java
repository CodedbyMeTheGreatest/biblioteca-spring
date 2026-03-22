package com.example.bibliotecaduoc.controller;
import com.example.bibliotecaduoc.model.Prestamo;
import com.example.bibliotecaduoc.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;


    @GetMapping
    public List<Prestamo> listarPrestamos(){
        return prestamoService.getPrestamos();
    }

    @PostMapping
    public Prestamo guardarPrestamo(@RequestBody Prestamo pstm) {
        return prestamoService.addPrestamo(pstm);
    }

    @GetMapping("/{id}")
    public Prestamo buscarPrestamo(@PathVariable int id) {
        return prestamoService.searchPrestamo(id);
    }

    @PutMapping("/{id}")
    public Prestamo actualizarPrestamo(@PathVariable int id, @RequestBody Prestamo pstm) {
        return prestamoService.updatePrestamo(pstm);
    }

    @DeleteMapping("/{id}")
    public String eliminarPrestamo(@PathVariable int id) {
        return prestamoService.deletePrestamo(id);
    }

}
