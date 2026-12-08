package org.example.gui;

import com.twelvedata.client.ApiException;
import com.twelvedata.client.model.IntervalEnum;
import com.twelvedata.client.model.TimeSeriesItem;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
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

    abstract class Chart{}

    private static double f(double x){
        return Math.sin(x);
    }

    private static double g(double x){
        return Math.cos(x);
    }

    @FXML
    HBox downBar;

    private ObservableList<Node> stockSetUp;

    @FXML
    LineChart<String,Number> lineChart;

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


    @FXML
    private void initialize(){
        stockSetUp = FXCollections.observableArrayList(downBar.getChildren());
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
        ToggleButton btn =(ToggleButton)e.getSource();
        Boolean b = btn.isSelected();
        if(b) {
            canvas.getChildren().remove(lineChart);
            canvas.getChildren().add(scatterChart);
            downBar.getChildren().removeAll(stockSetUp);
            FileChooser chooser = new FileChooser();
            Window window = ((Node) e.getSource()).getScene().getWindow();
            File file = chooser.showOpenDialog(window);
        }//Escena 2
        else {
            canvas.getChildren().remove(scatterChart);
            canvas.getChildren().add(lineChart);
            downBar.getChildren().setAll(stockSetUp);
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
