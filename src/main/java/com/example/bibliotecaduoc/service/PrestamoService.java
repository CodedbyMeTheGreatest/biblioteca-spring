package com.example.bibliotecaduoc.service;
import com.example.bibliotecaduoc.model.Prestamo;
import com.example.bibliotecaduoc.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PrestamoService {
    @Autowired

    private PrestamoRepository prestamoRepository;

    public List<Prestamo> getPrestamos() {
        return prestamoRepository.obtenerPrestamos();
    }

    public Prestamo addPrestamo(Prestamo pstm) {
        return prestamoRepository.agregarPrestamos(pstm);
    }

    public Prestamo searchPrestamo(int id) {
        return prestamoRepository.buscarPrestamosPorId(id);
    }

    public Prestamo updatePrestamo(Prestamo pstm) {
        return prestamoRepository.actualizarPrestamo(pstm);
    }

    public String deletePrestamo(int id) {
        prestamoRepository.eliminarPrestamos(id);
        return "Eliminado correctamente!!!";
    }

}
