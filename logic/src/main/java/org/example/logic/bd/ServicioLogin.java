package org.example.logic.bd;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;

/**
 * Reglas del login: registrar usuarios e iniciar sesion.
 * La interfaz grafica solo habla con esta clase; no sabe nada de SQL.
 */
public class ServicioLogin {

    // COMPOSICION: el servicio "tiene un" DAO para hablar con la base de datos
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    /** Crea un usuario nuevo. Lanza CredencialesInvalidasException si los datos no sirven. */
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

    /** Verifica usuario y contrasena. Si son correctos, guarda el usuario en la Sesion. */
    public Usuario iniciarSesion(String nombre, String contrasena) throws CredencialesInvalidasException, SQLException {
        Usuario usuario = usuarioDAO.buscarPorNombre(nombre);
        // Se compara el hash de lo que escribio con el hash guardado en la base de datos
        if (usuario == null || !usuario.getContrasenaHash().equals(hash(contrasena))) {
            throw new CredencialesInvalidasException("Usuario o contrasena incorrectos.");
        }
        Sesion.iniciar(usuario);
        return usuario;
    }

    /**
     * Convierte la contrasena en un codigo SHA-256 de 64 caracteres.
     * Es de una sola via: del codigo no se puede recuperar la contrasena.
     * Asi, si alguien ve la tabla "usuarios", no ve las contrasenas reales.
     */
    private static String hash(String texto) {
        try {
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] bytes = sha256.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e); // no pasa: todo Java trae SHA-256
        }
    }
}
