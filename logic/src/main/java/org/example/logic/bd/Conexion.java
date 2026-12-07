package org.example.logic.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Abre conexiones a la base de datos MySQL.
 * Es la misma idea del "TesterConexion" del PDF de clase, pero en un metodo reutilizable.
 */
public final class Conexion {

    // Datos de la conexion (igual que en el PDF: url, user, password)
    private static final String URL = "jdbc:mysql://localhost:3306/proyectopoo";
    private static final String USUARIO = "root";
    // Con XAMPP la clave de root viene vacia (""). Si tu MySQL tiene clave,
    // ponla en la variable de entorno MYSQL_PASSWORD para no subirla al repositorio.
    private static final String CONTRASENA =
            System.getenv("MYSQL_PASSWORD") != null ? System.getenv("MYSQL_PASSWORD") : "";

    // Constructor privado: esta clase no se instancia, solo se usan sus metodos static
    private Conexion() {
    }

    /**
     * Devuelve una conexion nueva. Quien la pida debe cerrarla
     * (lo hacemos con try-with-resources: try (Connection con = Conexion.conectar()) {...}).
     * Nota: el PDF usa Class.forName("com.mysql.jdbc.Driver"), pero desde Java 8 el driver
     * se registra solo, asi que no hace falta.
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
