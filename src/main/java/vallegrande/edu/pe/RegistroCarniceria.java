package vallegrande.edu.pe;

import javax.swing.*;
import java.awt.*;

public class RegistroCarniceria extends JFrame {
    private JPanel panelUsuario, panelEmpresa;
    private JToggleButton toggleTipo;

    public RegistroCarniceria() {
        // Configuración de ventana
        setTitle("Registro Carnicería");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Botón deslizable (toggle)
        JPanel panelTop = new JPanel();
        toggleTipo = new JToggleButton("Usuario");
        toggleTipo.addActionListener(e -> {
            if (toggleTipo.isSelected()) {
                toggleTipo.setText("Empresa");
                mostrarPanel(panelEmpresa);
            } else {
                toggleTipo.setText("Usuario");
                mostrarPanel(panelUsuario);
            }
        });
        panelTop.add(new JLabel("Registro como: "));
        panelTop.add(toggleTipo);
        add(panelTop, BorderLayout.NORTH);

        // Paneles de formularios
        panelUsuario = crearFormularioUsuario();
        panelEmpresa = crearFormularioEmpresa();

        // Mostrar usuario por defecto
        add(panelUsuario, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel crearFormularioUsuario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro Usuario"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        JTextField txtCorreo = new JTextField(20);
        JTextField txtNombre = new JTextField(20);
        JTextField txtInfo = new JTextField(20);
        JTextField txtDoc = new JTextField(20);
        JTextField txtCelular = new JTextField(20);
        JPasswordField txtClave = new JPasswordField(20);
        JPasswordField txtConfirmar = new JPasswordField(20);
        JCheckBox chkTerminos = new JCheckBox("Acepto términos y condiciones");

        // Añadir filas
        int fila = 0;
        gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1; panel.add(txtCorreo, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Nombre y Apellidos:"), gbc);
        gbc.gridx = 1; panel.add(txtNombre, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Información Profesional:"), gbc);
        gbc.gridx = 1; panel.add(txtInfo, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Tipo de Documento:"), gbc);
        gbc.gridx = 1; panel.add(txtDoc, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Celular:"), gbc);
        gbc.gridx = 1; panel.add(txtCelular, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1; panel.add(txtClave, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Confirmar Contraseña:"), gbc);
        gbc.gridx = 1; panel.add(txtConfirmar, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2; panel.add(chkTerminos, gbc);

        // Botón
        fila++; gbc.gridy = fila;
        JButton btnRegistrar = new JButton("Registrarse");
        btnRegistrar.addActionListener(e -> {
            if (txtCorreo.getText().isEmpty() || txtNombre.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios");
            } else {
                JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            }
        });
        panel.add(btnRegistrar, gbc);

        // Enlace iniciar sesión
        fila++; gbc.gridy = fila;
        JLabel lblLogin = new JLabel("¿Ya tienes cuenta? Iniciar sesión");
        lblLogin.setForeground(Color.BLUE);
        panel.add(lblLogin, gbc);

        return panel;
    }

    private JPanel crearFormularioEmpresa() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro Empresa"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        JTextField txtCorreo = new JTextField(20);
        JTextField txtRazon = new JTextField(20);
        JTextField txtDireccion = new JTextField(20);
        JTextField txtTipo = new JTextField(20);
        JTextField txtRuc = new JTextField(20);
        JTextField txtCelular = new JTextField(20);
        JPasswordField txtClave = new JPasswordField(20);
        JPasswordField txtConfirmar = new JPasswordField(20);
        JCheckBox chkTerminos = new JCheckBox("Acepto términos y condiciones");

        // Añadir filas
        int fila = 0;
        gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1; panel.add(txtCorreo, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Razón Social:"), gbc);
        gbc.gridx = 1; panel.add(txtRazon, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1; panel.add(txtDireccion, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Tipo de Empresa:"), gbc);
        gbc.gridx = 1; panel.add(txtTipo, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("RUC:"), gbc);
        gbc.gridx = 1; panel.add(txtRuc, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Celular:"), gbc);
        gbc.gridx = 1; panel.add(txtCelular, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1; panel.add(txtClave, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; panel.add(new JLabel("Confirmar Contraseña:"), gbc);
        gbc.gridx = 1; panel.add(txtConfirmar, gbc);

        fila++; gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2; panel.add(chkTerminos, gbc);

        // Botón
        fila++; gbc.gridy = fila;
        JButton btnRegistrar = new JButton("Registrarse");
        btnRegistrar.addActionListener(e -> {
            if (txtCorreo.getText().isEmpty() || txtRazon.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios");
            } else {
                JOptionPane.showMessageDialog(this, "Empresa registrada correctamente");
            }
        });
        panel.add(btnRegistrar, gbc);

        // Enlace iniciar sesión
        fila++; gbc.gridy = fila;
        JLabel lblLogin = new JLabel("¿Ya tienes cuenta? Iniciar sesión");
        lblLogin.setForeground(Color.BLUE);
        panel.add(lblLogin, gbc);

        return panel;
    }

    private void mostrarPanel(JPanel panel) {
        getContentPane().removeAll();
        add(((BorderLayout)getLayout()).getLayoutComponent(BorderLayout.NORTH), BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistroCarniceria::new);
    }
}
