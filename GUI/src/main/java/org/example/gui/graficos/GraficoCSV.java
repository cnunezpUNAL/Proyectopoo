package org.example.gui.graficos;

import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;

import java.util.ArrayList;
import java.util.List;

public abstract class GraficoCSV {                          // clase abstracta: padre de las graficas del csv

    protected XYChart<Number, Number> grafica;

    public GraficoCSV(XYChart<Number, Number> grafica) {
        this.grafica = grafica;
        grafica.setLegendVisible(false);
        grafica.setAnimated(false);
        AnchorPane.setBottomAnchor(grafica, 0.0);
        AnchorPane.setTopAnchor(grafica, 0.0);
        AnchorPane.setLeftAnchor(grafica, 0.0);
        AnchorPane.setRightAnchor(grafica, 44.0);
    }

    public abstract String getNombre();                     // cada hija dice que tipo de grafica es

    public XYChart<Number, Number> getGrafica() {
        return grafica;
    }

    public void dibujar(List<String[]> data, int x, int y) {
        String nombreX = data.getFirst()[x];
        String nombreY = data.getFirst()[y];

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        List<XYChart.Data<Number, Number>> puntos = new ArrayList<>();
        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE, maxY = -Double.MAX_VALUE;

        for (int i = 1; i < data.size(); i++) {
            try {
                double vx = Double.parseDouble(data.get(i)[x].trim());
                double vy = Double.parseDouble(data.get(i)[y].trim());
                puntos.add(new XYChart.Data<>(vx, vy));
                minX = Math.min(minX, vx);
                maxX = Math.max(maxX, vx);
                minY = Math.min(minY, vy);
                maxY = Math.max(maxY, vy);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
            }
        }
        series.getData().addAll(puntos);                    // se agregan todos de una vez, uno por uno es muy lento

        grafica.getData().clear();
        if (series.getData().isEmpty()) {
            grafica.setTitle("No hay datos numéricos en esas columnas");
            return;
        }

        grafica.setTitle(nombreY + " vs " + nombreX + " (" + getNombre() + ")");
        ajustarEje((NumberAxis) grafica.getXAxis(), minX, maxX, nombreX);
        ajustarEje((NumberAxis) grafica.getYAxis(), minY, maxY, nombreY);
        grafica.getData().add(series);

        Popup popup = new Popup();
        popup.setAutoHide(true);

        VBox infoBox = new VBox(4);
        infoBox.setStyle("-fx-background-color: #1e1e1e; -fx-padding: 8; -fx-background-radius: 6; -fx-border-color: #555; -fx-border-radius: 6;");
        Label xLabel = new Label();
        Label yLabel = new Label();
        xLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        yLabel.setStyle("-fx-text-fill: #4ade80;");
        infoBox.getChildren().addAll(xLabel, yLabel);
        popup.getContent().add(infoBox);

        for (XYChart.Data<Number, Number> dato : series.getData()) {
            Node nodo = dato.getNode();
            if (nodo != null) {
                nodo.setCursor(Cursor.HAND);
                nodo.setOnMouseClicked(evento -> {
                    xLabel.setText(nombreX + ": " + dato.getXValue());
                    yLabel.setText(nombreY + ": " + dato.getYValue());
                    popup.show(nodo.getScene().getWindow(), evento.getScreenX() + 10, evento.getScreenY() - 40);
                });
            }
        }
    }

    private void ajustarEje(NumberAxis eje, double min, double max, String nombre) {
        double margen = (max - min) * 0.05;
        if (margen == 0) {
            margen = (min == 0) ? 1 : Math.abs(min) * 0.1;
        }
        eje.setAutoRanging(false);
        eje.setLowerBound(min - margen);
        eje.setUpperBound(max + margen);
        eje.setTickUnit((eje.getUpperBound() - eje.getLowerBound()) / 10);
        eje.setLabel(nombre);
    }
}
