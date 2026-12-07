package org.example.logic.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) de la tabla "usuarios".
 * IMPLEMENTS: cumple el contrato de la interfaz Repositorio para el tipo Usuario.
 *
 * Pasos de JDBC (los mismos del PDF):
 *   1- Crear conexion   2- Crear Statement   3- Ejecutar SQL   4- Recorrer el ResultSet
 */
public class UsuarioDAO implements Repositorio<Usuario> {

    @Override
    public void guardar(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre_usuario, contrasena_hash) VALUES (?, ?)";
        // try-with-resources: cierra la conexion sola al terminar (como conexion.close() del PDF)
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // PreparedStatement en vez de concatenar texto: evita la inyeccion SQL
            ps.setString(1, usuario.getNombreUsuario());
            ps.setString(2, usuario.getContrasenaHash());
            ps.executeUpdate();

            // Le ponemos al objeto el id que genero MySQL (AUTO_INCREMENT)
            try (ResultSet llaves = ps.getGeneratedKeys()) {
                if (llaves.next()) {
                    usuario.setId(llaves.getInt(1));
                }
            }
        }
    }

    @Override
    public Usuario buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? crearDesdeFila(rs) : null;
            }
        }
    }

    @Override
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        // Igual que en el PDF: Statement + executeQuery + while (rs.next())
        try (Connection con = Conexion.conectar();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM usuarios")) {
            while (rs.next()) {
                lista.add(crearDesdeFila(rs));
            }
        }
        return lista;
    }

    /** Metodo propio de este DAO (no esta en la interfaz): buscar por nombre para el login. */
    public Usuario buscarPorNombre(String nombreUsuario) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? crearDesdeFila(rs) : null;
            }
        }
    }

    // Convierte la fila actual del ResultSet en un objeto Usuario
    private Usuario crearDesdeFila(ResultSet rs) throws SQLException {
        Timestamp fecha = rs.getTimestamp("fecha_registro");
        return new Usuario(
                rs.getInt("id"),
                rs.getString("nombre_usuario"),
                rs.getString("contrasena_hash"),
                fecha == null ? null : fecha.toLocalDateTime());
    }
}
