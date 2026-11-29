package co.edu.uptc.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    // URL de conexión.
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_libros?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root"; 

    private static final String CONTRASENA = "jimena9616."; 

    public static Connection obtenerConexion() {
        try {
            return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }

    // main solo para probar.
    public static void main(String[] args) {
        Connection conexion = obtenerConexion();
        if (conexion != null) {
            System.out.println("¡CONEXIÓN EXITOSA DESDE JAVA A MYSQL!");
        } else {
            System.out.println("FALLÓ LA CONEXIÓN.");
        }
    }
}