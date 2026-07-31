package com.loginapp.model;

/**
 * ABSTRACCION: clase abstracta base. No se puede instanciar directamente,
 * define el molde comun para cualquier tipo de persona del sistema.
 */
public abstract class Persona {

    // ENCAPSULAMIENTO: campos privados, solo accesibles mediante getters y setters
    private String nombre;
    private String apellido;
    private String telefono;
    private String correoElectronico;

    protected Persona() { }

    protected Persona(String nombre, String apellido, String telefono, String correoElectronico) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    // Metodo abstracto: obliga a las clases hijas a implementarlo a su manera (base del POLIMORFISMO)
    public abstract String obtenerInformacion();
}
