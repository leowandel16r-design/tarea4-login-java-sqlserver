package com.loginapp.model;

/**
 * HERENCIA: Usuario extiende de Persona y reutiliza sus campos/propiedades.
 */
public class Usuario extends Persona {

    private int id;
    private String nombreUsuario;
    private String contrasenaHash;

    public Usuario() {
        super();
    }

    public Usuario(String nombreUsuario, String nombre, String apellido, String telefono,
                    String correoElectronico, String contrasenaHash) {
        super(nombre, apellido, telefono, correoElectronico);
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getContrasenaHash() { return contrasenaHash; }
    public void setContrasenaHash(String contrasenaHash) { this.contrasenaHash = contrasenaHash; }

    // POLIMORFISMO: sobreescritura (@Override) del metodo abstracto definido en Persona
    @Override
    public String obtenerInformacion() {
        return getNombre() + " " + getApellido() + " | Usuario: " + nombreUsuario
                + " | Tel: " + getTelefono() + " | Correo: " + getCorreoElectronico();
    }
}
