package org.example.logic.bd;

import java.time.LocalDateTime;

/**
 * HERENCIA: un Usuario ES UNA Entidad (hereda el id).
 * ENCAPSULAMIENTO: los atributos son private y solo se leen con getters.
 * La contrasena nunca se guarda en texto plano, solo su hash.
 */
public class Usuario extends Entidad {

    private final String nombreUsuario;
    private final String contrasenaHash;
    private final LocalDateTime fechaRegistro;

    // SOBRECARGA de constructores (mismo nombre, distintos parametros):

    // 1) Usuario nuevo, recien registrado: todavia no tiene id ni fecha
    public Usuario(String nombreUsuario, String contrasenaHash) {
        super(); // llama al constructor de Entidad
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
        this.fechaRegistro = null;
    }

    // 2) Usuario leido de la base de datos: ya tiene id y fecha
    public Usuario(int id, String nombreUsuario, String contrasenaHash, LocalDateTime fechaRegistro) {
        super(id);
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    // Implementacion OBLIGATORIA del metodo abstracto de Entidad
    @Override
    public String describir() {
        return "Usuario #" + id + ": " + nombreUsuario;
    }
}
