package org.example.logic.bd;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;

public class ServicioLogin {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();       // composicion: el servicio tiene un dao

    public Usuario registrar(String nombre, String contrasena) throws CredencialesInvalidasException, SQLException {
        if (nombre.isBlank() || contrasena.isEmpty()) {
            throw new CredencialesInvalidasException("Escribe usuario y contrasena.");
        }
        if (contrasena.length() < 4) {
            throw new CredencialesInvalidasException("La contrasena debe tener al menos 4 caracteres.");
        }
        if (usuarioDAO.buscarPorNombre(nombre) != null) {
            throw new CredencialesInvalidasException("El usuario '" + nombre + "' ya existe.");
        }
        Usuario nuevo = new Usuario(nombre, hash(contrasena));
        usuarioDAO.guardar(nuevo);
        return nuevo;
    }

    public Usuario iniciarSesion(String nombre, String contrasena) throws CredencialesInvalidasException, SQLException {
        Usuario usuario = usuarioDAO.buscarPorNombre(nombre);
        if (usuario == null || !usuario.getContrasenaHash().equals(hash(contrasena))) {
            throw new CredencialesInvalidasException("Usuario o contrasena incorrectos.");
        }
        Sesion.iniciar(usuario);
        return usuario;
    }

    private static String hash(String texto) {
        try {
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");   // la contrasena se guarda como hash, nunca en texto
            byte[] bytes = sha256.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
