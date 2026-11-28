package co.edu.uptc.datos;

import co.edu.uptc.modelo.Cliente;
import java.util.ArrayList;
import java.util.List;

// Guarda a todos los clientes que se han registrado en la tienda.
// Es quien responde si un correo ya existe y quien valida el login.
public class RepositorioClientes {
    private List<Cliente> clientes = new ArrayList<>();

    public List<Cliente> getClientes() {
        return clientes;
    }

    // escribe la lista de clientes en clientes.json
    public void guardar() {
        AlmacenJson.guardarClientes(this);
    }

    // Se usa al registrarse, para no permitir correos repetidos
    public boolean correoRegistrado(String correo) {
        for (Cliente c : clientes) {
            if (c.getCorreo().equalsIgnoreCase(correo)) return true;
        }
        return false;
    }

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
        guardar(); 
    }

    // Busca un cliente por su correo; devuelve null si no existe
    public Cliente buscarPorCorreo(String correo) {
        for (Cliente c : clientes) {
            if (c.getCorreo().equalsIgnoreCase(correo)) return c;
        }
        return null;
    }
}