package co.edu.uptc.datos.dao;

import co.edu.uptc.datos.ConexionBD;
import co.edu.uptc.modelo.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    public boolean insertar(Libro libro) {
        String sql = "INSERT INTO libros (isbn, titulo, autor, anio_publicacion, categoria, editorial, numero_paginas, precio, cantidad_disponible, formato_libro) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, libro.getIsbn());
            pst.setString(2, libro.getTitulo());
            pst.setString(3, libro.getAutor());
            pst.setInt(4, libro.getAnioPublicacion());
            pst.setString(5, libro.getCategoria());
            pst.setString(6, libro.getEditorial());
            pst.setInt(7, libro.getNumeroPaginas());
            pst.setDouble(8, libro.getPrecio());
            pst.setInt(9, libro.getCantidadDisponible());
            pst.setString(10, libro.getFormatoLibro());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar libro: " + e.getMessage());
            return false;
        }
    }

    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection con = ConexionBD.obtenerConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(mapearLibro(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar libros: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Libro libro) {
        String sql = "UPDATE libros SET titulo=?, autor=?, anio_publicacion=?, categoria=?, editorial=?, numero_paginas=?, precio=?, cantidad_disponible=?, formato_libro=? WHERE isbn=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, libro.getTitulo());
            pst.setString(2, libro.getAutor());
            pst.setInt(3, libro.getAnioPublicacion());
            pst.setString(4, libro.getCategoria());
            pst.setString(5, libro.getEditorial());
            pst.setInt(6, libro.getNumeroPaginas());
            pst.setDouble(7, libro.getPrecio());
            pst.setInt(8, libro.getCantidadDisponible());
            pst.setString(9, libro.getFormatoLibro());
            pst.setString(10, libro.getIsbn());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String isbn) {
        String sql = "DELETE FROM libros WHERE isbn = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, isbn);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }

    private Libro mapearLibro(ResultSet rs) throws SQLException {
        return new Libro(
            rs.getString("isbn"),
            rs.getString("titulo"),
            rs.getString("autor"),
            rs.getInt("anio_publicacion"),
            rs.getString("categoria"),
            rs.getString("editorial"),
            rs.getInt("numero_paginas"),
            rs.getDouble("precio"),
            rs.getInt("cantidad_disponible"),
            rs.getString("formato_libro")
        );
    }
}