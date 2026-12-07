package org.example.gui.botones;

/**
 * HERENCIA: boton para acciones "delicadas" (Cerrar sesion). Color rojo.
 */
public class BotonPeligro extends BotonApp {

    @Override
    protected String getColor() {
        return "#c0392b";
    }
}
