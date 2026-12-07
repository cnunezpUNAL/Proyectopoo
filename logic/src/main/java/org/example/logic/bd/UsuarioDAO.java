package org.example.logic.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object): la unica clase que escribe SQL para la tabla "usuarios".
 * IMPLEMENTS: cumple el contrato de la interfaz Repositorio para el tipo Usuario.
 *
 * Pasos de JDBC (los mismos del PDF de clase):
 *   1- Crear conexion   2- Crear Statement   3- Ejecutar SQL   4- Recorrer el ResultSet
 */
public class UsuarioDAO implements Repositorio<Usuario> {

    @Override
    public void guardar(Usuario usuario) throws SQLException {
        // try (...) cierra la conexion solo al terminar (como conexion.close() del PDF)
        try (Connection con = Conexion.conectar()) {
            // PreparedStatement: los "?" se llenan aparte. Asi nadie puede meter SQL
            // escribiendo cosas raras en el campo de usuario (inyeccion SQL).
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO usuarios (nombre_usuario, contrasena_hash) VALUES (?, ?)");
            ps.setString(1, usuario.getNombreUsuario());
            ps.setString(2, usuario.getContrasenaHash());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        // Igual que en el PDF: Statement + executeQuery + while (rs.next())
        try (Connection con = Conexion.conectar()) {
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM usuarios");
            while (rs.next()) {
                lista.add(new Usuario(rs.getInt("id"), rs.getString("nombre_usuario"), rs.getString("contrasena_hash")));
            }
        }
        return lista;
    }

    /** Metodo propio de este DAO (no esta en la interfaz): buscar por nombre para el login. */
    public Usuario buscarPorNombre(String nombreUsuario) throws SQLException {
        try (Connection con = Conexion.conectar()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM usuarios WHERE nombre_usuario = ?");
            ps.setString(1, nombreUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(rs.getInt("id"), rs.getString("nombre_usuario"), rs.getString("contrasena_hash"));
            }
            return null; // no existe
        }
    }
}
