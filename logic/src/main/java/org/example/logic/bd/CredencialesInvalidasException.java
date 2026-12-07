package org.example.logic.bd;

/**
 * HERENCIA DE EXCEPCIONES: un error propio del login.
 * Al extender Exception, la GUI puede atraparlo por separado
 * (catch (CredencialesInvalidasException e)) y mostrar un mensaje amigable,
 * distinto a un error de conexion con la base de datos (SQLException).
 */
public class CredencialesInvalidasException extends Exception {

    public CredencialesInvalidasException(String mensaje) {
        super(mensaje); // el mensaje lo guarda la clase padre; se lee con getMessage()
    }
}
