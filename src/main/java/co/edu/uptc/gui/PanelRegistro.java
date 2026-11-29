package co.edu.uptc.gui;

import javax.swing.*;
import java.awt.*;
import co.edu.uptc.modelo.Cliente;
import co.edu.uptc.servicio.ClienteServicio;

public class PanelRegistro extends JPanel {

    private JTextField campoNombre = new JTextField(18);
    private JTextField campoCorreo = new JTextField(18);
    private JPasswordField campoContraseña = new JPasswordField(18);
    private JTextField campoDireccion = new JTextField(18);
    private JTextField campoTelefono = new JTextField(18);
    private JComboBox<String> campoTipoCliente = new JComboBox<>(new String[]{"Regular", "Premium"});
    private JLabel etiquetaError = new JLabel(" ");
    private VentanaPrincipal ventana;
    private ClienteServicio clienteServicio = new ClienteServicio();

    public PanelRegistro(VentanaPrincipal ventana) {
        this.ventana = ventana;
        construirInterfaz();
    }

    private void construirInterfaz() {
        setLayout(new GridBagLayout());
        JPanel caja = new JPanel(new GridBagLayout());
        caja.setBorder(BorderFactory.createTitledBorder("Registrarse"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 6, 5, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL; 
        c.weightx = 1.0;                          

        String[] etiquetas = {"Nombre Completo", "Correo electrónico", "Contraseña",
                "Dirección de envío", "Teléfono", "Tipo de cliente"};
        JComponent[] campos = {campoNombre, campoCorreo, campoContraseña,
                campoDireccion, campoTelefono, campoTipoCliente};

        for (int i = 0; i < etiquetas.length; i++) {
            c.gridy = i * 2;
            caja.add(new JLabel(etiquetas[i]), c);
            c.gridy = i * 2 + 1;
            caja.add(campos[i], c);
        }

        etiquetaError.setForeground(Color.RED);
        c.gridy = etiquetas.length * 2;
        caja.add(etiquetaError, c);

        JButton botonRegistrar = new JButton("Registrar");
        botonRegistrar.addActionListener(e -> registrar());
        c.gridy = etiquetas.length * 2 + 1;
        caja.add(botonRegistrar, c);

        JButton botonVolver = new JButton("Volver al inicio de sesión");
        botonVolver.addActionListener(e -> {
            limpiarCampos();
            ventana.mostrarPanelInicioSesion();
        });
        c.gridy = etiquetas.length * 2 + 2;
        caja.add(botonVolver, c);

        add(caja);
    }

    private void registrar() {
        String nombre = campoNombre.getText().trim();
        String correo = campoCorreo.getText().trim();
        String contrasena = new String(campoContraseña.getPassword()).trim();
        String direccion = campoDireccion.getText().trim();
        String telefono = campoTelefono.getText().trim();
        String tipoCliente = (String) campoTipoCliente.getSelectedItem();

        if (nombre.isEmpty()) { etiquetaError.setText("El nombre completo es obligatorio."); return; }
        // Validación de correo con Regex
        if (!correo.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            etiquetaError.setText("Ingresa un correo válido."); return;
        }
        if (direccion.isEmpty()) { etiquetaError.setText("La dirección de envío es obligatoria."); return; }
        // Validación de teléfono de 10 dígitos (Según el DAD)
        if (!telefono.matches("\\d{10}")) {
            etiquetaError.setText("Ingresa un teléfono válido de 10 dígitos."); return;
        }
        // Validación de contraseña mínimo 7 caracteres (Según el DAD)
        if (contrasena.length() < 7) {
            etiquetaError.setText("La contraseña debe tener mínimo 7 caracteres."); return;
        }

        Cliente nuevo = new Cliente(nombre, correo, "", direccion, telefono, tipoCliente, "CLIENTE");
        
        if (clienteServicio.registrarCliente(nuevo, contrasena)) {
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Cliente registrado con éxito. Ahora puedes iniciar sesión.");
            ventana.mostrarPanelInicioSesion();
        } else {
            etiquetaError.setText("Ese correo ya está registrado en la base de datos.");
        }
    }

    private void limpiarCampos() {
        campoNombre.setText("");
        campoCorreo.setText("");
        campoContraseña.setText("");
        campoDireccion.setText("");
        campoTelefono.setText("");
        campoTipoCliente.setSelectedIndex(0);
        etiquetaError.setText(" ");
    }
}