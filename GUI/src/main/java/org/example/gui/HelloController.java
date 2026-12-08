package org.example.gui;

import com.twelvedata.client.ApiException;
import com.twelvedata.client.model.IntervalEnum;
import com.twelvedata.client.model.TimeSeriesItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Popup;
import javafx.stage.Window;
import org.example.logic.Stock;
import org.example.logic.Wrapper.Https;

import java.io.File;
import java.io.IOException;
import java.lang.Math;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class HelloController{

    private static double f(double x){
        return Math.sin(x);
    }

    private static double g(double x){
        return Math.cos(x);
    }

    private ObservableList<Node> scatterSetUp = FXCollections.observableArrayList();

    @FXML
    MenuItem fileopener;

    @FXML
    AnchorPane upperBar;

    private ObservableList<Node> upperStockSetUp;

    @FXML
    HBox downBar;

    private ObservableList<Node> lowerStockSetUp;

    @FXML
    LineChart<String,Number> lineChart;

    ChoiceBox choiceBoxX;

    @FXML
    Label label;

    @FXML
    Button submit;

    @FXML
    TextField textfield;

    @FXML
    DatePicker eDate;
    @FXML
    DatePicker sDate;

    @FXML
    ChoiceBox choiceBox;

    @FXML
    ToggleButton changeScene;

    @FXML
    AnchorPane canvas;

    @FXML
    VBox myVbox;

    @FXML
    Button myboton;

    @FXML
    TextField AITF;

    ChoiceBox choiceBox1;

    @FXML
    ScatterChart scatterChart;

    private HBox bubble(String str){
        HBox myBubble = new HBox();
        Label text = new Label(str);
        text.setWrapText(true);
        text.setMaxWidth(myBubble.getPrefWidth());
        myBubble.setPadding(new Insets(5,5,5,5));
        myBubble.getChildren().add(text);
        VBox.setMargin(myBubble, new Insets(2.5,0,2.5,0));
        myBubble.setStyle("-fx-background-color: #cccccc;" +
                "-fx-border-color: #323131;");
        myboton.setDisable(true);
        return myBubble;
    }

    @FXML
    private void enable(){
        if(AITF.getText().isEmpty())
        myboton.setDisable(true);
        else
            myboton.setDisable(false);
    }

    private String Broadcast(String str) throws IOException, InterruptedException {
        return Https.response(Https.post(str));
    }

    @FXML
    private void chat(ActionEvent e) throws IOException, InterruptedException {
        myVbox.getChildren().add(bubble(AITF.getText()));
        try {
            HttpResponse<String> response = Https.post(AITF.getText());
            String text = Https.response(response);
            myVbox.getChildren().add(bubble(text));
        }
        catch (Exception ex){
            System.out.println(ex);
        }
        AITF.clear();
    }
    void drawScatterChart(File source) {
        List<String[]> data = Https.csvparser(source);
        if (data == null || data.size() < 2) {
            scatterChart.setTitle("El archivo está vacío o no es válido");
            return;
        }
        choiceBoxX = new ChoiceBox<>(FXCollections.observableArrayList(data.getFirst()));
        choiceBox1 = new ChoiceBox<>(FXCollections.observableArrayList(data.getFirst()));
        choiceBoxX.setLayoutX(180);
        choiceBox1.setLayoutX(440);
        upperBar.getChildren().add(choiceBoxX);
        upperBar.getChildren().add(choiceBox1);
        Button vizbtn = new Button("Visualize");
        vizbtn.setLayoutX(650);
        Label l1 = new Label("X AXIS");
        Label l2 = new Label("Y AXIS");
        l1.setLayoutX(140);
        l2.setLayoutX(400);
        upperBar.getChildren().addAll(l1, l2,vizbtn);
        vizbtn.setOnAction( (event) -> {tosubmit(data);

        });
    }
    void tosubmit(List<String[]> data){
        if (choiceBoxX.getValue() == null || choiceBox1.getValue() == null) {
            scatterChart.setTitle("Elige una columna para cada eje");
            return;
        }
        String nombreX = (String) choiceBoxX.getValue();
        String nombreY = (String) choiceBox1.getValue();

        // El índice seleccionado coincide con el índice de la columna en la cabecera
        int x = choiceBoxX.getSelectionModel().getSelectedIndex();
        int y = choiceBox1.getSelectionModel().getSelectedIndex();

        XYChart.Series series = new XYChart.Series();
        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE, maxY = -Double.MAX_VALUE;

        for (int i = 1; i < data.size(); i++) {
            try {
                double vx = Double.parseDouble(data.get(i)[x].trim());
                double vy = Double.parseDouble(data.get(i)[y].trim());
                series.getData().add(new XYChart.Data(vx, vy));
                minX = Math.min(minX, vx);
                maxX = Math.max(maxX, vx);
                minY = Math.min(minY, vy);
                maxY = Math.max(maxY, vy);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                // fila no numérica o incompleta: se ignora
            }
        }

        scatterChart.getData().clear();
        if (series.getData().isEmpty()) {
            scatterChart.setTitle("No hay datos numéricos en esas columnas");
            return;
        }

        scatterChart.setTitle(nombreY + " vs " + nombreX);
        scatterChart.setLegendVisible(false);
        ajustarEje((NumberAxis) scatterChart.getXAxis(), minX, maxX, nombreX);
        ajustarEje((NumberAxis) scatterChart.getYAxis(), minY, maxY, nombreY);
        scatterChart.getData().add(series);

        // --- Info al hacer clic en un punto ---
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

        for (Object obj : series.getData()) {
            XYChart.Data dato = (XYChart.Data) obj;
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
        if (margen == 0) {                       // todos los valores iguales
            margen = (min == 0) ? 1 : Math.abs(min) * 0.1;
        }
        eje.setAutoRanging(false);
        eje.setLowerBound(min - margen);
        eje.setUpperBound(max + margen);
        eje.setTickUnit((eje.getUpperBound() - eje.getLowerBound()) / 10);
        eje.setLabel(nombre);
    }
/*
        XYChart.Series series = new XYChart.Series();
        for(int i=1; i<data.size();i++)
            series.getData().add(new XYChart.Data(Double.parseDouble(data.get(i)[x]),Double.parseDouble(data.get(i)[y])));

        scatterChart.getData().clear();
        scatterChart.getData().add(series);
        Axis xaxis = scatterChart.getXAxis();
        xaxis.setLabel((String) choiceBox.getValue());
        Axis yaxis = scatterChart.getYAxis();
        yaxis.setLabel((String) choiceBox1.getValue());
        canvas.getChildren().add(scatterChart);*/



    @FXML
    private File filechoosing(ActionEvent e){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV", "*.csv"));
        File file = chooser.showOpenDialog(canvas.getScene().getWindow());
        if (file == null) return null;

        // Limpia todo lo del archivo anterior
        upperBar.getChildren().clear();
        scatterChart.getData().clear();
        scatterChart.setTitle(file.getName());

        Button scatterbtn = new Button("Scatter");
        Button linebtn = new Button("Line");
        scatterbtn.setLayoutX(60.0);
        upperBar.getChildren().addAll(scatterbtn, linebtn);
        scatterbtn.setOnAction(event -> {
            scatterbtn.setDisable(true);
            drawScatterChart(file);
        });
        return file;
    }


    @FXML
    private void initialize(){
        upperStockSetUp = FXCollections.observableArrayList(upperBar.getChildren());
        lowerStockSetUp = FXCollections.observableArrayList(downBar.getChildren());
        scatterChart = new ScatterChart<>(new NumberAxis(),new NumberAxis());
        scatterChart.setTitle("hola");
        myVbox.setPadding(new Insets(5,3,5,15));
        myVbox.getChildren().add(bubble("Hola"));
        changeScene.setSelected(false);
        eDate.setValue(LocalDate.now());
        sDate.setEditable(false);
        eDate.setEditable(false);
        sDate.setValue(LocalDate.now().minusDays(7));
        choiceBox.getItems().addAll(IntervalEnum.values());
        choiceBox.setValue(IntervalEnum.values()[3]);
        lineChart.setTitle("Testing Area");
        XYChart.Series series = new XYChart.Series();
        XYChart.Series series2 = new XYChart.Series();
        XYChart.Series series3 = new XYChart.Series();
        double t =-(Math.PI);
        for( int i = 0; i < 100; i++ ){
            t=t+0.1;
            series.getData().add(new XYChart.Data(String.valueOf(t), f(t)));
            series3.getData().add(new XYChart.Data(t, f(t)));
            if(t==Math.round(t)){
            series2.getData().add(new XYChart.Data(String.valueOf(t), g(t)));}
        }
        scatterChart.getData().add(series3);
        AnchorPane.setBottomAnchor(scatterChart,0.0);
        AnchorPane.setTopAnchor(scatterChart,0.0);
        AnchorPane.setLeftAnchor(scatterChart,0.0);
        AnchorPane.setRightAnchor(scatterChart,44.0);
        scatterChart.setPrefWidth(lineChart.getPrefWidth());
        scatterChart.setPrefHeight(lineChart.getPrefHeight());
        lineChart.setCreateSymbols(true);
        lineChart.getData().add(series2);
        lineChart.getData().add(series);
        NumberAxis yaxis = (NumberAxis) lineChart.getYAxis();
        CategoryAxis xaxis = (CategoryAxis) lineChart.getXAxis();

        yaxis.setTickUnit(10);
        lineChart.setAnimated(false);
        lineChart.setOpacity(1);
    }
    int xticksetter(int n){
        if(n<=10){
            return 1;
        }
        else {
            int mod = n % 20;
            return (n - mod) / 20;
        }
    }


    private void submit(ActionEvent event){
        LocalDateTime endate = ((DatePicker)(event.getSource())).getValue().atTime(LocalTime.of(4,0));
    }
    @FXML
    private void changescene(ActionEvent e){
        ToggleButton btn = (ToggleButton) e.getSource();
        if (btn.isSelected()) {   // Escena 2
            canvas.getChildren().remove(lineChart);
            if (!canvas.getChildren().contains(scatterChart))
                canvas.getChildren().add(scatterChart);
            downBar.getChildren().removeAll(lowerStockSetUp);
            upperBar.getChildren().setAll(scatterSetUp);      // restaura los controles del scatter
            fileopener.setDisable(false);
        } else {                  // Escena 1
            scatterSetUp = FXCollections.observableArrayList(upperBar.getChildren()); // los guarda
            canvas.getChildren().remove(scatterChart);
            if (!canvas.getChildren().contains(lineChart))
                canvas.getChildren().add(lineChart);
            downBar.getChildren().setAll(lowerStockSetUp);
            upperBar.getChildren().setAll(upperStockSetUp);
            fileopener.setDisable(true);
        }
    }
    private void changescene2(ActionEvent e){
        LineChart pepe = (LineChart)canvas.getChildren().getFirst();
        pepe.setOpacity(1);
    }

    @FXML
    private void toSubmit(ActionEvent event){
        if(textfield.getText().isEmpty());
        else {
            label.setText(textfield.getText().toUpperCase());
            textfield.clear();
            try {
                Stock stock = new Stock(label.getText());
                List<TimeSeriesItem> list = stock.history(sDate.getValue().atTime(LocalTime.of(9,30)).toString(),eDate.getValue().atTime(LocalTime.of(16,0)).toString(),(IntervalEnum) choiceBox.getValue());
                lineChart.getData().clear();
                CategoryAxis xaxis = (CategoryAxis) lineChart.getXAxis();//Debug candidate
                xaxis.getCategories().clear();//D
                XYChart.Series series = new XYChart.Series();
                double min= Double.parseDouble(list.getFirst().getClose());
                double max= Double.parseDouble(list.getFirst().getClose());
                int num = xticksetter(list.size());
                for (int i = list.size()-1; i >=0; i--){
                    TimeSeriesItem item = list.get(i);
                    min = (Double.parseDouble(item.getClose())<min)? Double.parseDouble(item.getClose()): min;
                    max = (Double.parseDouble(item.getClose())>max)? Double.parseDouble(item.getClose()): max;
                    series.getData().add(new XYChart.Data(item.getDatetime().substring(0,item.getDatetime().lastIndexOf(":")), Double.parseDouble(item.getClose())));
                }
                lineChart.getYAxis().autoRangingProperty().setValue(false);
                NumberAxis yaxis = (NumberAxis) lineChart.getYAxis();
                xaxis.setTickLabelRotation(360);
                yaxis.setLowerBound(min-min/10);
                yaxis.setUpperBound(max+max/10);
                yaxis.setTickUnit(10);
                lineChart.getData().add(series);
                Popup popup = new Popup();
                popup.setAutoHide(true);

                VBox infoBox = new VBox(4);
                infoBox.setStyle("-fx-background-color: #1e1e1e; -fx-padding: 8; -fx-background-radius: 6; -fx-border-color: #555; -fx-border-radius: 6;");
                Label dateLabel = new Label();
                Label priceLabel = new Label();
                dateLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
                priceLabel.setStyle("-fx-text-fill: #4ade80;");
                infoBox.getChildren().addAll(dateLabel, priceLabel);
                popup.getContent().add(infoBox);

                for (Object obj : series.getData()) {
                    XYChart.Data dato = (XYChart.Data) obj;
                    Node Dnodo = dato.getNode();
                    if (Dnodo != null) {
                        Dnodo.setOpacity(0);
                        double cprice = ((Double)dato.getYValue());

                        Dnodo.setOnMouseClicked(evento -> {
                            dateLabel.setText("Date: " + dato.getXValue());
                            priceLabel.setText("Close: " + Math.round(cprice));
                            popup.show(Dnodo.getScene().getWindow(), evento.getScreenX() + 10, evento.getScreenY() - 40);
                        });
                    }
                }
                lineChart.setTitle(stock.getName());
                lineChart.setOpacity(1);

            } catch (ApiException e) {
                throw new RuntimeException(e);
            }
        }
    }




}
