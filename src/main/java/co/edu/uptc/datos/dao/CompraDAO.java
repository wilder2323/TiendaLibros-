package co.edu.uptc.datos.dao;

import co.edu.uptc.datos.ConexionBD;
import co.edu.uptc.modelo.Compra;
import co.edu.uptc.modelo.ItemCarrito;
import java.sql.*;

public class CompraDAO {

    public boolean registrarCompra(Compra compra) {
        String sqlCompra = "INSERT INTO compras (id_cliente, subtotal, total_impuestos, descuento, total_compra, metodo_pago) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_compra (id_compra, isbn, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
        String sqlActualizarStock = "UPDATE libros SET cantidad_disponible = cantidad_disponible - ? WHERE isbn = ?";

        Connection con = null;
        try {
            con = ConexionBD.obtenerConexion();
            con.setAutoCommit(false); // Inicia transacción

            // 1. Insertar la Compra (Cabecera)
            PreparedStatement pstCompra = con.prepareStatement(sqlCompra, Statement.RETURN_GENERATED_KEYS);
            pstCompra.setInt(1, compra.getCliente().getIdCliente());
            pstCompra.setDouble(2, compra.getSubtotal());
            pstCompra.setDouble(3, compra.getTotalImpuestos());
            pstCompra.setDouble(4, compra.getDescuento());
            pstCompra.setDouble(5, compra.getTotalCompra());
            pstCompra.setString(6, compra.getMetodoPago());
            pstCompra.executeUpdate();

            // Obtener el ID generado de la compra
            ResultSet rs = pstCompra.getGeneratedKeys();
            int idCompra = 0;
            if (rs.next()) {
                idCompra = rs.getInt(1);
                compra.setIdCompra(idCompra); // Le asigna el ID a nuestro objeto
            }

            // 2. Insertar el Detalle y Actualizar Stock
            PreparedStatement pstDetalle = con.prepareStatement(sqlDetalle);
            PreparedStatement pstStock = con.prepareStatement(sqlActualizarStock);

            for (ItemCarrito item : compra.getLibrosComprados()) {
                // Guardar detalle
                pstDetalle.setInt(1, idCompra);
                pstDetalle.setString(2, item.getLibro().getIsbn());
                pstDetalle.setInt(3, item.getCantidad());
                pstDetalle.setDouble(4, item.getLibro().getPrecio());
                pstDetalle.executeUpdate();

                // Actualizar stock
                pstStock.setInt(1, item.getCantidad());
                pstStock.setString(2, item.getLibro().getIsbn());
                pstStock.executeUpdate();
            }

            con.commit(); // Si todo salió bien, guarda los cambios
            return true;

        } catch (SQLException e) {
            System.err.println("Error al registrar compra: " + e.getMessage());
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            return false;
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
        }
    }
}