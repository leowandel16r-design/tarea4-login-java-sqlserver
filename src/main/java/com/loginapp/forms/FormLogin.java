package com.loginapp.forms;

import com.loginapp.dal.UsuarioRepository;
import com.loginapp.model.Usuario;
import com.loginapp.util.PasswordHasher;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class FormLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnEntrar;
    private JButton lnkRegistrarse;

    private final UsuarioRepository repo = new UsuarioRepository();

    public FormLogin() {
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        JLabel titulo = new JLabel("LOGIN");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        titulo.setBounds(150, 20, 200, 30);
        add(titulo);

        JLabel lblUsuario = new JLabel("Nombre de Usuario:");
        lblUsuario.setBounds(60, 70, 200, 20);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(60, 92, 280, 26);
        add(txtUsuario);

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(60, 128, 200, 20);
        add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(60, 150, 280, 26);
        add(txtContrasena);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(60, 195, 280, 32);
        btnEntrar.addActionListener(this::onEntrar);
        add(btnEntrar);

        lnkRegistrarse = new JButton("Registrarse");
        lnkRegistrarse.setBounds(150, 235, 110, 25);
        lnkRegistrarse.setBorderPainted(false);
        lnkRegistrarse.setContentAreaFilled(false);
        lnkRegistrarse.setForeground(Color.BLUE.darker());
        lnkRegistrarse.addActionListener(this::onRegistrarse);
        add(lnkRegistrarse);

        getRootPane().setDefaultButton(btnEntrar);
    }

    private void onEntrar(ActionEvent e) {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        // REQUISITO: si algun campo esta vacio, mostrar mensaje de error
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar su usuario y contraseña, si no está registrado debe registrarse.",
                    "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Usuario encontrado = repo.buscarPorNombreUsuario(usuario);
            if (encontrado == null || !encontrado.getContrasenaHash().equals(PasswordHasher.hash(contrasena))) {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos, si no está registrado debe registrarse.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Login correcto: se cierra el login y se abre la pantalla principal
            this.dispose();
            FormPrincipal principal = new FormPrincipal();
            principal.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos.\nRevisa los datos en dal/ConexionDB.java\n\nDetalle: " + ex.getMessage(),
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onRegistrarse(ActionEvent e) {
        FormRegistro registro = new FormRegistro(this);
        registro.setVisible(true);
    }
}
