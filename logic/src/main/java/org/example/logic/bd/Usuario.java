package org.example.logic.bd;

/**
 * HERENCIA: un Usuario ES UNA Entidad (hereda el id).
 * ENCAPSULAMIENTO: los atributos son private y solo se leen con getters.
 */
public class Usuario extends Entidad {

    private String nombreUsuario;
    private String contrasenaHash; // nunca la contrasena real, solo su hash

    // SOBRECARGA de constructores (mismo nombre, distintos parametros):

    // 1) Usuario nuevo que se va a registrar: todavia no tiene id (lo pone MySQL)
    public Usuario(String nombreUsuario, String contrasenaHash) {
        this(0, nombreUsuario, contrasenaHash);
    }

    // 2) Usuario leido de la base de datos: ya tiene id
    public Usuario(int id, String nombreUsuario, String contrasenaHash) {
        super(id); // llama al constructor de Entidad
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    // Implementacion OBLIGATORIA del metodo abstracto de Entidad
    @Override
    public String describir() {
        return "Usuario #" + id + ": " + nombreUsuario;
    }
}
