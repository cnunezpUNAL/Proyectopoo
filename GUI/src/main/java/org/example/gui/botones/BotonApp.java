package org.example.gui.botones;

import javafx.scene.control.Button;
import javafx.scene.layout.Region;

public abstract class BotonApp extends Button {             // padre de todos los botones de la app

    public BotonApp() {
        super();
        setStyle("-fx-background-color: " + getColor() + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-padding: 6 14 6 14;"
                + "-fx-cursor: hand;");
        setMinWidth(Region.USE_PREF_SIZE);
    }

    protected abstract String getColor();                   // cada boton hijo define su color
}
