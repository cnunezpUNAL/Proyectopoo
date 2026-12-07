package org.example.logic.bd;

/**
 * Recuerda que usuario inicio sesion, para que cualquier pantalla pueda saberlo.
 * Todo es STATIC: hay una sola sesion para toda la aplicacion.
 */
public final class Sesion {

    private static Usuario usuarioActual;

    private Sesion() {
    }

    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public static boolean hayUsuario() {
        return usuarioActual != null;
    }

    public static void cerrar() {
        usuarioActual = null;
    }
}
