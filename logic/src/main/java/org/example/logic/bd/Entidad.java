package org.example.logic.bd;

/**
 * CLASE ABSTRACTA: representa cualquier cosa que se guarda como fila en una tabla.
 * Todas las filas tienen un id, asi que ese atributo vive aqui y las hijas lo HEREDAN.
 * No se puede hacer "new Entidad()": solo existen Usuario y Consulta.
 */
public abstract class Entidad {

    protected int id; // protected: las clases hijas pueden usarlo directamente

    // Constructor para un objeto nuevo que todavia no esta en la base de datos (id = 0)
    protected Entidad() {
        this.id = 0;
    }

    // Constructor para un objeto que se leyo de la base de datos (ya tiene id)
    protected Entidad(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    // Solo los DAO (mismo paquete) le asignan el id que genera MySQL al insertar
    void setId(int id) {
        this.id = id;
    }

    /**
     * METODO ABSTRACTO: no tiene cuerpo. Cada clase hija esta OBLIGADA a implementarlo
     * a su manera (Usuario y Consulta se describen distinto).
     */
    public abstract String describir();

    /**
     * POLIMORFISMO: toString() llama a describir(), y se ejecuta la version
     * de la clase real del objeto (Usuario o Consulta).
     */
    @Override
    public String toString() {
        return describir();
    }
}
