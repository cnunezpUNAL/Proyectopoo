package org.example.gui.graficos;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;

public class GraficoLinea extends GraficoCSV {              // herencia: es una grafica del csv con puntos unidos

    public GraficoLinea() {
        super(new LineChart<>(new NumberAxis(), new NumberAxis()));
        ((LineChart<Number, Number>) grafica).setCreateSymbols(false);
    }

    @Override
    public String getNombre() {
        return "Line";
    }
}
