package org.example.logic.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements Repositorio<Usuario> {   // aqui esta el sql de la tabla usuarios

    @Override
    public void guardar(Usuario usuario) throws SQLException {
        try (Connection con = Conexion.conectar()) {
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
        try (Connection con = Conexion.conectar()) {
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM usuarios");   // statement + executequery + resultset como en la guia
            while (rs.next()) {
                lista.add(new Usuario(rs.getInt("id"), rs.getString("nombre_usuario"), rs.getString("contrasena_hash")));
            }
        }
        return lista;
    }

    public Usuario buscarPorNombre(String nombreUsuario) throws SQLException {
        try (Connection con = Conexion.conectar()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM usuarios WHERE nombre_usuario = ?");
            ps.setString(1, nombreUsuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(rs.getInt("id"), rs.getString("nombre_usuario"), rs.getString("contrasena_hash"));
            }
            return null;
        }
    }
}
