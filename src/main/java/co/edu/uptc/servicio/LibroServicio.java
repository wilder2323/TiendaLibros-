package co.edu.uptc.servicio;

import co.edu.uptc.datos.dao.LibroDAO;
import co.edu.uptc.modelo.Libro;
import java.util.List;

public class LibroServicio {
    private LibroDAO libroDAO = new LibroDAO();

    public boolean registrarLibro(Libro libro) {
        // Aquí podrías agregar validaciones extra antes de guardar
        if (libro.getIsbn() == null || libro.getIsbn().trim().isEmpty()) {
            return false;
        }
        return libroDAO.insertar(libro);
    }

    public List<Libro> obtenerTodos() {
        return libroDAO.listarTodos();
    }

    public boolean actualizarLibro(Libro libro) {
        return libroDAO.actualizar(libro);
    }

    public boolean eliminarLibro(String isbn) {
        // (Nota: Aquí después validaremos que no tenga ventas asociadas)
        return libroDAO.eliminar(isbn);
    }
}