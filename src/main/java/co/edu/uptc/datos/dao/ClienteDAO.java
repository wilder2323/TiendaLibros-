package co.edu.uptc.datos.dao;

import co.edu.uptc.datos.ConexionBD;
import co.edu.uptc.modelo.Cliente;
import java.sql.*;

public class ClienteDAO {

    public boolean insertar(Cliente cliente) {
        String sql = "INSERT INTO clientes (nombre_completo, correo, contrasena_hash, direccion_envio, telefono, tipo_cliente, rol) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, cliente.getNombreCompleto());
            pst.setString(2, cliente.getCorreo());
            pst.setString(3, cliente.getContrasena());
            pst.setString(4, cliente.getDireccionEnvio());
            pst.setString(5, cliente.getTelefono());
            pst.setString(6, cliente.getTipoCliente());
            pst.setString(7, cliente.getRol());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }

    public Cliente buscarPorCorreo(String correo) {
        String sql = "SELECT * FROM clientes WHERE correo = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, correo);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente();
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setNombreCompleto(rs.getString("nombre_completo"));
                    c.setCorreo(rs.getString("correo"));
                    c.setContrasena(rs.getString("contrasena_hash"));
                    c.setDireccionEnvio(rs.getString("direccion_envio"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setTipoCliente(rs.getString("tipo_cliente"));
                    c.setRol(rs.getString("rol"));
                    return c;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cliente: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre_completo=?, correo=?, direccion_envio=?, telefono=? WHERE id_cliente=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, cliente.getNombreCompleto());
            pst.setString(2, cliente.getCorreo());
            pst.setString(3, cliente.getDireccionEnvio());
            pst.setString(4, cliente.getTelefono());
            pst.setInt(5, cliente.getIdCliente());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }
}