package org.example.logic.bd;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;

/**
 * Reglas del login: registrar usuarios e iniciar sesion.
 * La GUI solo habla con esta clase; no sabe nada de SQL.
 */
public class ServicioLogin {

    private static final int LONGITUD_MINIMA_CONTRASENA = 4;

    // COMPOSICION: el servicio "tiene un" DAO para hablar con la base de datos
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /** Crea un usuario nuevo. Lanza CredencialesInvalidasException si los datos no sirven. */
    public Usuario registrar(String nombreUsuario, String contrasena)
            throws CredencialesInvalidasException, SQLException {
        validarCampos(nombreUsuario, contrasena);
        if (contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            throw new CredencialesInvalidasException(
                    "La contrasena debe tener al menos " + LONGITUD_MINIMA_CONTRASENA + " caracteres.");
        }
        if (usuarioDAO.buscarPorNombre(nombreUsuario.trim()) != null) {
            throw new CredencialesInvalidasException("El usuario '" + nombreUsuario.trim() + "' ya existe.");
        }
        Usuario nuevo = new Usuario(nombreUsuario.trim(), hash(contrasena));
        usuarioDAO.guardar(nuevo);
        return nuevo;
    }

    /** Verifica usuario y contrasena. Si son correctos, guarda el usuario en la Sesion. */
    public Usuario iniciarSesion(String nombreUsuario, String contrasena)
            throws CredencialesInvalidasException, SQLException {
        validarCampos(nombreUsuario, contrasena);
        Usuario usuario = usuarioDAO.buscarPorNombre(nombreUsuario.trim());
        // Se compara el hash de lo que escribio con el hash guardado; la contrasena real nunca se guarda
        if (usuario == null || !usuario.getContrasenaHash().equals(hash(contrasena))) {
            throw new CredencialesInvalidasException("Usuario o contrasena incorrectos.");
        }
        Sesion.iniciar(usuario);
        return usuario;
    }

    private void validarCampos(String nombreUsuario, String contrasena) throws CredencialesInvalidasException {
        if (nombreUsuario == null || nombreUsuario.isBlank() || contrasena == null || contrasena.isEmpty()) {
            throw new CredencialesInvalidasException("Escribe usuario y contrasena.");
        }
    }

    /**
     * Convierte la contrasena en un hash SHA-256 (64 caracteres hexadecimales).
     * Es de una sola via: del hash no se puede recuperar la contrasena.
     * MessageDigest viene incluido en Java, no hace falta ninguna libreria.
     */
    static String hash(String texto) {
        try {
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] bytes = sha256.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e); // no pasa: todo Java lo trae
        }
    }
}
