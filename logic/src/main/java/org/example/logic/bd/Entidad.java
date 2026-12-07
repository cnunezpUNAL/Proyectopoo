package org.example.logic.bd;

/**
 * CLASE ABSTRACTA: representa cualquier cosa que se guarda como fila en una tabla.
 * Todas las filas tienen un id, asi que ese atributo vive aqui y las hijas lo HEREDAN.
 * No se puede hacer "new Entidad()": solo existen Usuario y Consulta.
 */
public abstract class Entidad {

    protected int id; // protected: las clases hijas pueden usarlo directamente

    public Entidad(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    /**
     * METODO ABSTRACTO: no tiene cuerpo. Cada clase hija esta OBLIGADA
     * a escribirlo a su manera (Usuario y Consulta se describen distinto).
     */
    public abstract String describir();

    /**
     * POLIMORFISMO: toString() llama a describir(), y se ejecuta la version
     * de la clase real del objeto (Usuario o Consulta).
     * Por eso las listas de la interfaz grafica muestran bien cada objeto.
     */
    @Override
    public String toString() {
        return describir();
    }
}
