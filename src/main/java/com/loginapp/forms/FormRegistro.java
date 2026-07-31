package com.loginapp.forms;

import com.loginapp.dal.UsuarioRepository;
import com.loginapp.model.Usuario;
import com.loginapp.util.PasswordHasher;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Este formulario se usa en dos modos:
 *  - Registro de un usuario nuevo (constructor con el padre Window)
 *  - Edicion de un usuario existente, usado por el boton ACTUALIZAR de FormPrincipal
 */
public class FormRegistro extends JDialog {

    private JTextField txtNombreUsuario, txtNombre, txtApellido, txtTelefono, txtCorreo;
    private JPasswordField txtContrasena, txtConfirmar;
    private JButton btnGuardar;

    private final UsuarioRepository repo = new UsuarioRepository();
    private final boolean modoEdicion;
    private final Usuario usuarioEditar;

    private boolean guardadoExitoso = false;
    public boolean isGuardadoExitoso() { return guardadoExitoso; }

    // Modo REGISTRO (usuario nuevo)
    public FormRegistro(Window parent) {
        super(parent, "Registro", ModalityType.APPLICATION_MODAL);
        this.modoEdicion = false;
        this.usuarioEditar = null;
        inicializarComponentes();
    }

    // Modo EDICION (actualizar usuario existente)
    public FormRegistro(Window parent, Usuario usuario) {
        super(parent, "Actualizar Usuario", ModalityType.APPLICATION_MODAL);
        this.modoEdicion = true;
        this.usuarioEditar = usuario;
        inicializarComponentes();
        cargarDatosEdicion();
    }

    private void inicializarComponentes() {
        setSize(440, modoEdicion ? 420 : 540);
        setResizable(true);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(null);

        int y = 20;

        agregarEtiqueta("Nombre de Usuario:", y);
        txtNombreUsuario = agregarCampo(y + 20);
        y += 55;

        agregarEtiqueta("Nombre:", y);
        txtNombre = agregarCampo(y + 20);
        y += 55;

        agregarEtiqueta("Apellido:", y);
        txtApellido = agregarCampo(y + 20);
        y += 55;

        agregarEtiqueta("Número de Teléfono:", y);
        txtTelefono = agregarCampo(y + 20);
        y += 55;

        agregarEtiqueta("Correo Electrónico:", y);
        txtCorreo = agregarCampo(y + 20);
        y += 55;

        agregarEtiqueta("Contraseña:", y);
        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(70, y + 20, 280, 26);
        add(txtContrasena);
        y += 55;

        if (!modoEdicion) {
            agregarEtiqueta("Confirmar Contraseña:", y);
            txtConfirmar = new JPasswordField();
            txtConfirmar.setBounds(70, y + 20, 280, 26);
            add(txtConfirmar);
            y += 55;
        } else {
            // En modo edicion no se cambia el usuario ni la contraseña desde aqui
            txtNombreUsuario.setEnabled(false);
            txtContrasena.setEnabled(false);
            txtContrasena.setText("********");
        }

        btnGuardar = new JButton(modoEdicion ? "Actualizar" : "Registrar");
        btnGuardar.setBounds(70, y + 10, 280, 32);
        btnGuardar.addActionListener(e -> {
            if (modoEdicion) guardarEdicion(); else guardarNuevo();
        });
        add(btnGuardar);
        getRootPane().setDefaultButton(btnGuardar);
    }

    private void agregarEtiqueta(String texto, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(70, y, 280, 20);
        add(lbl);
    }

    private JTextField agregarCampo(int y) {
        JTextField txt = new JTextField();
        txt.setBounds(70, y, 280, 26);
        add(txt);
        return txt;
    }

    private void cargarDatosEdicion() {
        txtNombreUsuario.setText(usuarioEditar.getNombreUsuario());
        txtNombre.setText(usuarioEditar.getNombre());
        txtApellido.setText(usuarioEditar.getApellido());
        txtTelefono.setText(usuarioEditar.getTelefono());
        txtCorreo.setText(usuarioEditar.getCorreoElectronico());
    }

    private void guardarNuevo() {
        // REQUISITO: todos los campos son obligatorios; si falta alguno, indicarlo
        List<String> faltantes = new ArrayList<>();
        if (txtNombreUsuario.getText().trim().isEmpty()) faltantes.add("Nombre de Usuario");
        if (txtNombre.getText().trim().isEmpty()) faltantes.add("Nombre");
        if (txtApellido.getText().trim().isEmpty()) faltantes.add("Apellido");
        if (txtTelefono.getText().trim().isEmpty()) faltantes.add("Número de Teléfono");
        if (txtCorreo.getText().trim().isEmpty()) faltantes.add("Correo Electrónico");
        String contrasena = new String(txtContrasena.getPassword());
        String confirmar = new String(txtConfirmar.getPassword());
        if (contrasena.isEmpty()) faltantes.add("Contraseña");
        if (confirmar.isEmpty()) faltantes.add("Confirmar Contraseña");

        if (!faltantes.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Los siguientes campos son obligatorios:\n- " + String.join("\n- ", faltantes),
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // REQUISITO: contraseña y confirmacion deben coincidir
        if (!contrasena.equals(confirmar)) {
            JOptionPane.showMessageDialog(this,
                    "La contraseña y la confirmación de contraseña no coinciden.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if (repo.existeNombreUsuario(txtNombreUsuario.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya está registrado.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Usuario nuevoUsuario = new Usuario(
                    txtNombreUsuario.getText().trim(),
                    txtNombre.getText().trim(),
                    txtApellido.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtCorreo.getText().trim(),
                    PasswordHasher.hash(contrasena)
            );

            if (repo.agregar(nuevoUsuario)) {
                guardadoExitoso = true;
                JOptionPane.showMessageDialog(this, "Usuario registrado con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void guardarEdicion() {
        List<String> faltantes = new ArrayList<>();
        if (txtNombre.getText().trim().isEmpty()) faltantes.add("Nombre");
        if (txtApellido.getText().trim().isEmpty()) faltantes.add("Apellido");
        if (txtTelefono.getText().trim().isEmpty()) faltantes.add("Número de Teléfono");
        if (txtCorreo.getText().trim().isEmpty()) faltantes.add("Correo Electrónico");

        if (!faltantes.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Los siguientes campos son obligatorios:\n- " + String.join("\n- ", faltantes),
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            usuarioEditar.setNombre(txtNombre.getText().trim());
            usuarioEditar.setApellido(txtApellido.getText().trim());
            usuarioEditar.setTelefono(txtTelefono.getText().trim());
            usuarioEditar.setCorreoElectronico(txtCorreo.getText().trim());

            if (repo.actualizar(usuarioEditar)) {
                guardadoExitoso = true;
                JOptionPane.showMessageDialog(this, "Usuario actualizado con éxito.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
