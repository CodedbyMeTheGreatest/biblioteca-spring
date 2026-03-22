package com.example.bibliotecaduoc.repository;
import com.example.bibliotecaduoc.model.Prestamo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PrestamoRepository {

    private List<Prestamo> listaPrestamos = new ArrayList<>();
    @Autowired
    private LibroRepository libroRepository;

    //id incremental
    public int idIncremental() {
        if(listaPrestamos.isEmpty()){
            return 1;
        }else{
            return listaPrestamos.getLast().getId_prestamo() +1;
        }
    }

    public boolean idLibroTrue(int idLibro) {
        if(libroRepository.buscarPorId(idLibro) != null){
            return true;
        }
        return false;

    }

    public List<Prestamo> obtenerPrestamos(){
        return listaPrestamos;
    }

    //Agregar prestamos
    public Prestamo agregarPrestamos(Prestamo pstm){
        int idLibro = pstm.getId_libro();
        if(listaPrestamos != null) {
            pstm.setId_prestamo(idIncremental());
            if(idLibroTrue(idLibro)){
                listaPrestamos.add(pstm);
            }
        }
        return pstm;
    }

    //Buscar prestamo por ID
    public Prestamo buscarPrestamosPorId(int id){
        for(Prestamo pstm:listaPrestamos){
            if(pstm.getId_prestamo()==id){
                return pstm;
            }
        }
        return null;
    }

    //Buscar prestamos por id de los libros

    //Actualizar prestamo por ID
    public Prestamo actualizarPrestamo(Prestamo pstm){
        for(int i=0; i < listaPrestamos.size(); i++){
            if(listaPrestamos.get(i).getId_prestamo()==pstm.getId_prestamo()){
                if(idLibroTrue(pstm.getId_libro())){
                    listaPrestamos.set(i, pstm);
                }
            }
        }
        return pstm;
    }

    //Eliminar prestamo por ID
    public void eliminarPrestamos(int id){
        Prestamo pstm = buscarPrestamosPorId(id);
        if(pstm!=null){
            listaPrestamos.remove(pstm);
        }
    }
}
