package co.edu.uptc.servicio;

import co.edu.uptc.datos.dao.ClienteDAO;
import co.edu.uptc.modelo.Cliente;
import org.mindrot.jbcrypt.BCrypt;

public class ClienteServicio {
    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean registrarCliente(Cliente cliente, String contrasenaPlana) {
        // Si el correo ya existe, no lo registra
        if (clienteDAO.buscarPorCorreo(cliente.getCorreo()) != null) {
            return false;
        }
        // ENCRIPTA LA CONTRASEÑA ANTES DE GUARDARLA
        String hash = BCrypt.hashpw(contrasenaPlana, BCrypt.gensalt());
        cliente.setContrasena(hash);
        
        return clienteDAO.insertar(cliente);
    }

    public Cliente login(String correo, String contrasenaPlana) {
        Cliente cliente = clienteDAO.buscarPorCorreo(correo);
        // Si el cliente existe, verifica si la contraseña ingresada coincide con el hash
        if (cliente != null && BCrypt.checkpw(contrasenaPlana, cliente.getContrasena())) {
            return cliente;
        }
        return null;
    }

    public boolean actualizarCliente(Cliente cliente) {
        return clienteDAO.actualizar(cliente);
    }
}