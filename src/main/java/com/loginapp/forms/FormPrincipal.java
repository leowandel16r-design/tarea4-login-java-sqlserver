package com.loginapp.forms;

import com.loginapp.dal.UsuarioRepository;
import com.loginapp.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormPrincipal extends JFrame {

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevo, btnActualizar, btnEliminar, btnCerrarSeccion;

    private final UsuarioRepository repo = new UsuarioRepository();
    private List<Usuario> usuariosActuales;

    private static final String[] COLUMNAS = { "Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario" };

    public FormPrincipal() {
        inicializarComponentes();
        cargarUsuarios();
    }

    private void inicializarComponentes() {
        setTitle("Clientes Registrados");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Clientes Registrados");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 0));
        add(titulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setRowHeight(24);
        tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tablaUsuarios);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        btnNuevo = new JButton("Nuevo");
        btnNuevo.addActionListener(e -> onNuevo());

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> onActualizar());

        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> onEliminar());

        btnCerrarSeccion = new JButton("Cerrar Sección");
        btnCerrarSeccion.addActionListener(e -> onCerrarSeccion());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrarSeccion);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarUsuarios() {
        try {
            usuariosActuales = repo.obtenerTodos();
            modeloTabla.setRowCount(0);
            for (Usuario u : usuariosActuales) {
                modeloTabla.addRow(new Object[] {
                        u.getNombre(), u.getApellido(), u.getTelefono(), u.getCorreoElectronico(), u.getNombreUsuario()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Usuario obtenerSeleccionado() {
        int fila = tablaUsuarios.getSelectedRow();
        if (fila == -1 || usuariosActuales == null || fila >= usuariosActuales.size()) return null;
        return usuariosActuales.get(fila);
    }

    private void onNuevo() {
        FormRegistro registro = new FormRegistro(this);
        registro.setVisible(true);
        cargarUsuarios(); // REQUISITO: los cambios se reflejan automaticamente
    }

    private void onActualizar() {
        Usuario seleccionado = obtenerSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para actualizar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        FormRegistro edicion = new FormRegistro(this, seleccionado);
        edicion.setVisible(true);
        cargarUsuarios();
    }

    private void onEliminar() {
        Usuario seleccionado = obtenerSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para eliminar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar a " + seleccionado.getNombre() + " " + seleccionado.getApellido() + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirmar == JOptionPane.YES_OPTION) {
            try {
                repo.eliminar(seleccionado.getId());
                cargarUsuarios();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void onCerrarSeccion() {
        FormLogin login = new FormLogin();
        login.setVisible(true);
        this.dispose();
    }
}
