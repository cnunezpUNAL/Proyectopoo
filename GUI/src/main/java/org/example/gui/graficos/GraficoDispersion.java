package org.example.gui.graficos;

import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;

public class GraficoDispersion extends GraficoCSV {         // herencia: es una grafica del csv con puntos sueltos

    public GraficoDispersion() {
        super(new ScatterChart<>(new NumberAxis(), new NumberAxis()));
    }

    @Override
    public String getNombre() {
        return "Scatter";
    }
}
