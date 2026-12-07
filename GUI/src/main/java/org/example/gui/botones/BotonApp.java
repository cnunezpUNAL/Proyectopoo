package org.example.gui.botones;

import javafx.scene.control.Button;
import javafx.scene.layout.Region;

/**
 * SUPERCLASE ABSTRACTA de todos los botones de la aplicacion.
 * HERENCIA: BotonApp ES UN Button de JavaFX, asi que hereda todo lo de un boton normal
 * (texto, onAction, deshabilitar...) y le agrega un estilo comun.
 *
 * Cada clase hija decide su color con getColor() (POLIMORFISMO).
 */
public abstract class BotonApp extends Button {

    public BotonApp() {
        super();
        // Estilo comun a TODOS los botones; solo cambia el color de fondo
        setStyle("-fx-background-color: " + getColor() + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-padding: 6 14 6 14;"
                + "-fx-cursor: hand;");
        // El boton nunca se encoge menos que su texto (asi no aparece "...")
        setMinWidth(Region.USE_PREF_SIZE);
    }

    /** METODO ABSTRACTO: cada tipo de boton tiene su propio color. */
    protected abstract String getColor();
}
