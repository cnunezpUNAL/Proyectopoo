package org.example.logic.bd;

public final class Sesion {

    private static Usuario usuarioActual;                   // static: una sola sesion para toda la app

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
