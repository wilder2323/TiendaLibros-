package co.edu.uptc.gui;

import javax.swing.*;
import java.awt.*;
import co.edu.uptc.modelo.Cliente;
import co.edu.uptc.servicio.ClienteServicio;

public class PanelInicioSesion extends JPanel {

    private JTextField campoCorreo = new JTextField(18);
    private JPasswordField campoContraseña = new JPasswordField(18);
    private JLabel etiquetaError = new JLabel(" ");
    private VentanaPrincipal ventana;
    private ClienteServicio clienteServicio = new ClienteServicio();

    public PanelInicioSesion(VentanaPrincipal ventana) {
        this.ventana = ventana;
        construirInterfaz();
    }

    private void construirInterfaz() {
        setLayout(new GridBagLayout());
        JPanel caja = new JPanel(new GridBagLayout());
        caja.setBorder(BorderFactory.createTitledBorder("Tienda Virtual de Libros"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;

        c.gridy = 0; caja.add(new JLabel("Correo electrónico"), c);
        c.gridy = 1; caja.add(campoCorreo, c);
        c.gridy = 2; caja.add(new JLabel("Contraseña"), c);
        c.gridy = 3; caja.add(campoContraseña, c);

        etiquetaError.setForeground(Color.RED);
        c.gridy = 4; caja.add(etiquetaError, c);

        JButton botonIniciarSesion = new JButton("Iniciar sesión");
        botonIniciarSesion.addActionListener(e -> autenticar());
        c.gridy = 5; caja.add(botonIniciarSesion, c);

        JButton botonRegistrarse = new JButton("Registrarse");
        botonRegistrarse.addActionListener(e -> {
            limpiarCampos();
            ventana.mostrarPanelRegistro();
        });
        c.gridy = 6; caja.add(botonRegistrarse, c);

        add(caja);
    }

    private void autenticar() {
        String correo = campoCorreo.getText().trim();
        String contrasena = new String(campoContraseña.getPassword()).trim();

        if (correo.isEmpty() || contrasena.isEmpty()) {
            etiquetaError.setText("Ingresa correo y contraseña.");
            return;
        }

        // El servicio verifica el hash de BCrypt
        Cliente cliente = clienteServicio.login(correo, contrasena);
        
        if (cliente == null) {
            etiquetaError.setText("Correo o contraseña incorrectos.");
            return;
        }

        ventana.setClienteActual(cliente);
        limpiarCampos();
        ventana.mostrarPanelCatalogo();
    }

    public void limpiarCampos() {
        campoCorreo.setText("");
        campoContraseña.setText("");
        etiquetaError.setText(" ");
    }
}