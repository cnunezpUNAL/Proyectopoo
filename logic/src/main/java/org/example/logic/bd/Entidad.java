package org.example.logic.bd;

public abstract class Entidad {                             // clase abstracta: padre de usuario y consulta

    protected int id;

    public Entidad(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract String describir();

    @Override
    public String toString() {
        return describir();                                 // polimorfismo: usa el describir de la clase real
    }
}
