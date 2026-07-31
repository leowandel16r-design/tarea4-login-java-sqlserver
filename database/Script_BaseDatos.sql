-- =======================================================
-- Ejecutar este script en SQL Server Management Studio 21
-- =======================================================

CREATE DATABASE LoginDB;
GO

USE LoginDB;
GO

CREATE TABLE Usuarios (
    Id                INT IDENTITY(1,1) PRIMARY KEY,
    NombreUsuario     NVARCHAR(50)  NOT NULL UNIQUE,
    Nombre            NVARCHAR(50)  NOT NULL,
    Apellido          NVARCHAR(50)  NOT NULL,
    Telefono          NVARCHAR(20)  NOT NULL,
    CorreoElectronico NVARCHAR(100) NOT NULL,
    ContrasenaHash    NVARCHAR(256) NOT NULL
);
GO

-- (Opcional) Usuario de prueba, contraseña: 123456
-- El hash corresponde a SHA-256("123456")
INSERT INTO Usuarios (NombreUsuario, Nombre, Apellido, Telefono, CorreoElectronico, ContrasenaHash)
VALUES ('admin', 'Admin', 'Prueba', '8095551234', 'admin@correo.com',
        '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c');
GO

-- =======================================================
-- IMPORTANTE: habilitar autenticacion mixta (usuario/contraseña)
-- para poder conectarte desde Java con JDBC:
--   1. Clic derecho en el servidor (en el Explorador de Objetos de SSMS) -> Propiedades
--   2. Seguridad -> selecciona "Modo de autenticación de SQL Server y Windows"
--   3. Reinicia el servicio de SQL Server
--   4. En Seguridad -> Inicios de sesión, verifica/activa el usuario "sa" y ponle contraseña
-- Tambien asegurate de que el protocolo TCP/IP este habilitado en
-- "SQL Server Configuration Manager" (puerto 1433).
-- =======================================================
