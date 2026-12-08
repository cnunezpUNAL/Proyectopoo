package org.example.logic.bd;

public class CredencialesInvalidasException extends Exception {   // excepcion propia del login

    public CredencialesInvalidasException(String mensaje) {
        super(mensaje);
    }
}
