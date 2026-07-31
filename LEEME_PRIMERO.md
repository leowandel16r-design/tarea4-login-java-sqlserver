# Tarea 4 - Sistema de Login y Registro (Java Swing + SQL Server)

Tecnología: **Java + Swing/AWT** con base de datos en **SQL Server** (en vez de MySQL — el mandato dice
Java/Swing/Awt son "recomendados", MySQL es recomendado pero no obligatorio; puedes usar SQL Server sin problema).

## 1. Crear la base de datos (SQL Server Management Studio 21)

1. Abre **SSMS 21** y conéctate a tu servidor.
2. Abre `database/Script_BaseDatos.sql` y ejecútalo (F5). Esto crea `LoginDB`, la tabla `Usuarios`
   y un usuario de prueba (`admin` / `123456`).
3. **Importante:** para conectarte desde Java necesitas autenticación de SQL Server (usuario/contraseña),
   no solo autenticación de Windows. El script trae al final los pasos para activarla (resumen: clic derecho
   en el servidor → Propiedades → Seguridad → "Modo de autenticación de SQL Server y Windows" → reiniciar el
   servicio → en Seguridad → Inicios de sesión, activa `sa` y ponle una contraseña).
4. Verifica que el protocolo **TCP/IP** esté habilitado en **SQL Server Configuration Manager** (puerto 1433).

## 2. Configurar la conexión en el código

Abre `src/main/java/com/loginapp/dal/ConexionDB.java` y edita:

```java
private String url = "jdbc:sqlserver://localhost:1433;databaseName=LoginDB;encrypt=true;trustServerCertificate=true;";
private String usuario = "sa";
private String password = "TU_PASSWORD";
```

Cambia `localhost` por el nombre/IP de tu servidor si no es local, y pon la contraseña real de `sa`
(o del usuario que hayas creado en SSMS).

## 3. Importar y ejecutar en Eclipse

1. Descomprime el ZIP.
2. En Eclipse: **File → Import → Maven → Existing Maven Projects** → selecciona la carpeta `LoginAppJava`.
3. Eclipse descargará automáticamente el driver `mssql-jdbc` desde Maven (necesita internet la primera vez).
4. Clic derecho en el proyecto → **Run As → Java Application** → selecciona la clase `Main` (en el paquete `com.loginapp`).

### Alternativa sin Eclipse (línea de comandos, con Maven instalado)
```
mvn clean package
java -jar target/LoginApp-jar-with-dependencies.jar
```

## Estructura del proyecto (para explicar en tu video)

```
src/main/java/com/loginapp/
├── model/
│   ├── Persona.java        → ABSTRACCIÓN + ENCAPSULAMIENTO (clase abstracta, campos privados)
│   └── Usuario.java        → HERENCIA (extends Persona) + POLIMORFISMO (@Override obtenerInformacion)
├── util/
│   └── PasswordHasher.java → encripta la contraseña (SHA-256) antes de guardarla
├── dal/
│   ├── ConexionDB.java      → PATRÓN SINGLETON (una sola instancia de configuración de conexión)
│   ├── IRepositorio.java    → interfaz genérica CRUD
│   ├── UsuarioFactory.java  → PATRÓN FACTORY (crea objetos Usuario desde el ResultSet)
│   └── UsuarioRepository.java → acceso a datos (INSERT, SELECT, UPDATE, DELETE)
├── forms/
│   ├── FormLogin.java      → pantalla de login (JFrame)
│   ├── FormRegistro.java   → registro y también edición (JDialog, botón Actualizar)
│   └── FormPrincipal.java  → listado de usuarios con Nuevo/Actualizar/Eliminar/Cerrar Sección
└── Main.java                → punto de entrada
```

## Requisitos del mandato cubiertos

- ✅ Login con usuario/contraseña, contraseña oculta (`JPasswordField`)
- ✅ Registro con todos los campos pedidos (usuario, nombre, apellido, teléfono, correo, contraseña, confirmar)
- ✅ Mensaje de error si falta usuario/contraseña al iniciar sesión
- ✅ Mensaje de error indicando el/los campo(s) faltante(s) al registrarse
- ✅ Mensaje de error si contraseña y confirmación no coinciden
- ✅ Al iniciar sesión correctamente se cierra el login y se abre la pantalla principal
- ✅ Botón Cerrar Sección regresa al login
- ✅ Actualizar y Eliminar usuarios, con refresco automático de la tabla
- ✅ POO: Abstracción, Encapsulamiento, Herencia, Polimorfismo
- ✅ Patrones de diseño: Singleton (conexión) y Factory (creación de Usuario)

## Para tu entrega (según el documento)

- Link del repositorio GitHub (sube esta carpeta tal cual, incluye el `.sql`)
- Link del video (2 minutos, mostrando tu cara, explicando cada funcionalidad)
- **No subas** las carpetas `target/` (ya está en `.gitignore`)
