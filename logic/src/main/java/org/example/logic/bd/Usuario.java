package org.example.logic.bd;

public class Usuario extends Entidad {                      // herencia: hereda el id de entidad

    private String nombreUsuario;
    private String contrasenaHash;

    public Usuario(String nombreUsuario, String contrasenaHash) {
        this(0, nombreUsuario, contrasenaHash);
    }

    public Usuario(int id, String nombreUsuario, String contrasenaHash) {
        super(id);
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    @Override
    public String describir() {
        return "Usuario #" + id + ": " + nombreUsuario;
    }
}
