package com.loginapp.dal;

import com.loginapp.model.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * PATRON FACTORY: centraliza y encapsula la logica de creacion de objetos
 * Usuario a partir de los datos crudos que vienen de la base de datos.
 */
public class UsuarioFactory {

    private UsuarioFactory() { }

    public static Usuario crearDesdeResultSet(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario(
                rs.getString("NombreUsuario"),
                rs.getString("Nombre"),
                rs.getString("Apellido"),
                rs.getString("Telefono"),
                rs.getString("CorreoElectronico"),
                rs.getString("ContrasenaHash")
        );
        usuario.setId(rs.getInt("Id"));
        return usuario;
    }
}
