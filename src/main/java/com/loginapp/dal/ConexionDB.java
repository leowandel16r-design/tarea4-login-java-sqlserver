package com.loginapp.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * PATRON SINGLETON: garantiza que exista una unica instancia que administra
 * la configuracion de conexion a SQL Server en toda la aplicacion.
 */
public class ConexionDB {

    private static ConexionDB instancia;

    // =====================================================================
    // EDITA ESTOS DATOS CON LOS DE TU SQL SERVER (visibles en SSMS 21)
    // Si usas autenticacion de SQL Server (usuario y contraseña):
    //   URL:      jdbc:sqlserver://NOMBRE_SERVIDOR:1433;databaseName=LoginDB;encrypt=true;trustServerCertificate=true;
    //   usuario:  sa
    //   password: TU_PASSWORD
    // Si usas autenticacion de Windows, revisa el LEEME_PRIMERO.md
    // =====================================================================
    private String url = "jdbc:sqlserver://localhost:1433;databaseName=LoginDB;encrypt=true;trustServerCertificate=true;";
    private String usuario = "sa";
    private String password = "12345";

    private ConexionDB() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC de SQL Server", e);
        }
    }

    public static synchronized ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, password);
    }

    public void setUrl(String url) { this.url = url; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setPassword(String password) { this.password = password; }
}
