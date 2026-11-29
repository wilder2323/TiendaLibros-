package co.edu.uptc.servicio;

import co.edu.uptc.datos.Bitacora;
import co.edu.uptc.datos.dao.CompraDAO;
import co.edu.uptc.modelo.Compra;

public class CompraServicio {
    
    private CompraDAO compraDAO = new CompraDAO();

    public boolean procesarCompra(Compra compra) {
        // 1. Guardar en Base de Datos (Compras y Detalle_Compra)
        boolean exito = compraDAO.registrarCompra(compra);
        
        // 2. Si se guardó bien, registrar en el TXT (Bitácora)
        if (exito) {
            Bitacora.registrar(compra.getCliente().getCorreo(), 
                "COMPRA EXITOSA - Total: $" + compra.getTotalCompra() + " - Método: " + compra.getMetodoPago());
        }
        
        return exito;
    }
}