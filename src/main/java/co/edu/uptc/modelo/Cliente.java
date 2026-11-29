package co.edu.uptc.modelo;

public class Cliente {
    private int idCliente;
    private String nombreCompleto;
    private String correo;
    private String contrasena; // esta linea para guardar el HASH, no la contraseña real
    private String direccionEnvio;
    private String telefono;
    private String tipoCliente;
    private String rol;

    // Constructor vacío y constructores para facilitar la creación
    public Cliente() {}

    public Cliente(String nombreCompleto, String correo, String contrasena, String direccionEnvio, String telefono, String tipoCliente, String rol) {
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.contrasena = contrasena;
        this.direccionEnvio = direccionEnvio;
        this.telefono = telefono;
        this.tipoCliente = tipoCliente;
        this.rol = rol;
    }

    public boolean esPremium() {
        return "Premium".equalsIgnoreCase(tipoCliente);
    }
    
    public boolean esAdmin() {
        return "ADMIN".equalsIgnoreCase(rol);
    }

    // Getters y Setters
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}