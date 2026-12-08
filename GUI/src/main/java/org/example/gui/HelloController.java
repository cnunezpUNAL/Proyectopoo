package org.example.gui;

import com.twelvedata.client.model.IntervalEnum;
import com.twelvedata.client.model.TimeSeriesItem;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Popup;
import javafx.stage.Stage;
import org.example.gui.botones.BotonPrincipal;
import org.example.gui.botones.BotonSecundario;
import org.example.gui.graficos.GraficoCSV;
import org.example.gui.graficos.GraficoDispersion;
import org.example.gui.graficos.GraficoLinea;
import org.example.logic.Crypto;
import org.example.logic.Product;
import org.example.logic.Stock;
import org.example.logic.Wrapper.Https;
import org.example.logic.analisis.Indicador;
import org.example.logic.analisis.LectorCSV;
import org.example.logic.analisis.MediaMovil;
import org.example.logic.analisis.Tendencia;
import org.example.logic.bd.Consulta;
import org.example.logic.bd.ConsultaDAO;
import org.example.logic.bd.Sesion;

import java.io.File;
import java.io.IOException;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.time.LocalDate;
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
    ToggleButton indicadores;

    @FXML
    AnchorPane canvas;

    @FXML
    VBox myVbox;

    @FXML
    Button myboton;

    @FXML
    TextField AITF;

    ChoiceBox choiceBox1;

    private GraficoCSV grafico = new GraficoDispersion();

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

    void drawChart(GraficoCSV nuevo, List<String[]> data) {
        if (data == null || data.size() < 2) {
            grafico.getGrafica().setTitle("El archivo está vacío o no es válido");
            return;
        }
        canvas.getChildren().remove(grafico.getGrafica());
        grafico = nuevo;                                    // polimorfismo: puede ser dispersion o linea
        grafico.getGrafica().setTitle("Elige una columna para cada eje");
        canvas.getChildren().add(grafico.getGrafica());

        if (choiceBoxX != null && upperBar.getChildren().contains(choiceBoxX)) {
            if (choiceBoxX.getValue() != null && choiceBox1.getValue() != null) {
                tosubmit(data);
            }
            return;
        }
        choiceBoxX = new ChoiceBox<>(FXCollections.observableArrayList(data.getFirst()));
        choiceBox1 = new ChoiceBox<>(FXCollections.observableArrayList(data.getFirst()));
        choiceBoxX.setLayoutX(205);
        choiceBox1.setLayoutX(465);
        upperBar.getChildren().add(choiceBoxX);
        upperBar.getChildren().add(choiceBox1);
        Button vizbtn = new BotonPrincipal();
        vizbtn.setText("Visualize");
        vizbtn.setLayoutX(675);
        Label l1 = new Label("X AXIS");
        Label l2 = new Label("Y AXIS");
        l1.setLayoutX(160);
        l2.setLayoutX(420);
        upperBar.getChildren().addAll(l1, l2,vizbtn);
        vizbtn.setOnAction( (event) -> tosubmit(data));
    }

    void tosubmit(List<String[]> data){
        if (choiceBoxX.getValue() == null || choiceBox1.getValue() == null) {
            grafico.getGrafica().setTitle("Elige una columna para cada eje");
            return;
        }
        int x = choiceBoxX.getSelectionModel().getSelectedIndex();
        int y = choiceBox1.getSelectionModel().getSelectedIndex();
        grafico.dibujar(data, x, y);                        // cada grafica se dibuja a su manera
    }

    @FXML
    private File filechoosing(ActionEvent e){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV", "*.csv"));
        File file = chooser.showOpenDialog(canvas.getScene().getWindow());
        if (file == null) return null;

        List<String[]> data = LectorCSV.leer(file);
        upperBar.getChildren().clear();
        grafico.getGrafica().getData().clear();
        grafico.getGrafica().setTitle(file.getName());

        Button scatterbtn = new BotonSecundario();
        Button linebtn = new BotonSecundario();
        scatterbtn.setText("Scatter");
        linebtn.setText("Line");
        scatterbtn.setLayoutX(65.0);
        upperBar.getChildren().addAll(scatterbtn, linebtn);
        scatterbtn.setOnAction(event -> drawChart(new GraficoDispersion(), data));
        linebtn.setOnAction(event -> drawChart(new GraficoLinea(), data));
        return file;
    }


    @FXML
    private void initialize(){
        upperStockSetUp = FXCollections.observableArrayList(upperBar.getChildren());
        lowerStockSetUp = FXCollections.observableArrayList(downBar.getChildren());
        grafico.getGrafica().setTitle("Abre un archivo CSV en File > Open");
        fileopener.setDisable(true);
        myVbox.setPadding(new Insets(5,3,5,15));
        myVbox.getChildren().add(bubble("Hola, soy el asistente de IA. Preguntame lo que quieras."));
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
        grafico.getGrafica().getData().add(series3);
        lineChart.setCreateSymbols(true);
        lineChart.getData().add(series2);
        lineChart.getData().add(series);
        NumberAxis yaxis = (NumberAxis) lineChart.getYAxis();
        CategoryAxis xaxis = (CategoryAxis) lineChart.getXAxis();

        yaxis.setTickUnit(10);
        lineChart.setAnimated(false);
        lineChart.setOpacity(1);
    }

    @FXML
    private void changescene(ActionEvent e){
        ToggleButton btn = (ToggleButton) e.getSource();
        if (btn.isSelected()) {
            canvas.getChildren().remove(lineChart);
            if (!canvas.getChildren().contains(grafico.getGrafica()))
                canvas.getChildren().add(grafico.getGrafica());
            downBar.getChildren().removeAll(lowerStockSetUp);
            upperBar.getChildren().setAll(scatterSetUp);
            fileopener.setDisable(false);
        } else {
            scatterSetUp = FXCollections.observableArrayList(upperBar.getChildren());
            canvas.getChildren().remove(grafico.getGrafica());
            if (!canvas.getChildren().contains(lineChart))
                canvas.getChildren().add(lineChart);
            downBar.getChildren().setAll(lowerStockSetUp);
            upperBar.getChildren().setAll(upperStockSetUp);
            fileopener.setDisable(true);
        }
    }

    private Indicador[] listaIndicadores = { new MediaMovil(5), new Tendencia() };   // polimorfismo: arreglo de la interfaz con clases distintas

    private String[] fechas = new String[0];
    private double[] precios = new double[0];

    @FXML
    private void cambiarIndicadores(ActionEvent e){
        if (precios.length == 0) {
            return;
        }
        if (indicadores.isSelected()) {
            dibujarIndicadores();
        } else {
            quitarIndicadores();
        }
    }

    private void dibujarIndicadores() {
        quitarIndicadores();
        for (Indicador indicador : listaIndicadores) {
            double[] valores = indicador.calcular(precios); // cada indicador calcula a su manera

            XYChart.Series<String, Number> serie = new XYChart.Series<>();
            serie.setName(indicador.getNombre());
            for (int i = 0; i < valores.length; i++) {
                serie.getData().add(new XYChart.Data<>(fechas[i], valores[i]));
            }
            lineChart.getData().add(serie);

            for (XYChart.Data<String, Number> punto : serie.getData()) {
                if (punto.getNode() != null) {
                    punto.getNode().setVisible(false);
                }
            }
        }
    }

    private void quitarIndicadores() {
        while (lineChart.getData().size() > 1) {
            lineChart.getData().remove(1);
        }
    }

    @FXML
    private void toSubmit(ActionEvent event){
        if(textfield.getText().isEmpty());
        else {
            label.setText(textfield.getText().toUpperCase());
            textfield.clear();
            try {
                Product producto;                           // polimorfismo: variable del padre, objeto de la hija
                if (label.getText().contains("/")) {
                    producto = new Crypto(label.getText());
                } else {
                    producto = new Stock(label.getText());
                }
                List<TimeSeriesItem> list = producto.history(sDate.getValue().atTime(LocalTime.of(9,30)).toString(),eDate.getValue().atTime(LocalTime.of(16,0)).toString(),(IntervalEnum) choiceBox.getValue());
                if (list == null || list.isEmpty()) {
                    mostrarError("No hay datos de " + label.getText() + " para esas fechas. Prueba un rango mas amplio.");
                    return;
                }
                lineChart.getData().clear();
                CategoryAxis xaxis = (CategoryAxis) lineChart.getXAxis();
                xaxis.getCategories().clear();
                XYChart.Series series = new XYChart.Series();
                double min= Double.parseDouble(list.getFirst().getClose());
                double max= Double.parseDouble(list.getFirst().getClose());
                fechas = new String[list.size()];
                precios = new double[list.size()];
                int k = 0;
                for (int i = list.size()-1; i >=0; i--){
                    TimeSeriesItem item = list.get(i);
                    min = (Double.parseDouble(item.getClose())<min)? Double.parseDouble(item.getClose()): min;
                    max = (Double.parseDouble(item.getClose())>max)? Double.parseDouble(item.getClose()): max;
                    series.getData().add(new XYChart.Data(item.getDatetime().substring(0,item.getDatetime().lastIndexOf(":")), Double.parseDouble(item.getClose())));
                    fechas[k] = item.getDatetime().substring(0,item.getDatetime().lastIndexOf(":"));
                    precios[k] = Double.parseDouble(item.getClose());
                    k++;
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
                lineChart.setTitle(producto.getName() + " (" + producto.getTipo() + ")");   // gettipo cambia segun la clase real
                lineChart.setOpacity(1);
                guardarConsulta(producto.getTicker());
                if (indicadores.isSelected()) {
                    dibujarIndicadores();
                }

            } catch (Exception e) {
                mostrarError("No se pudo buscar " + label.getText() + ". Revisa que el ticker este bien escrito y que tengas internet.");
            }
        }
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    private void cerrarSesion(ActionEvent e) {
        Sesion.cerrar();
        Stage ventana = (Stage) ((Node) e.getSource()).getScene().getWindow();
        try {
            HelloApplication.mostrarLogin(ventana);
        } catch (IOException ex) {
            mostrarError("No se pudo abrir la pantalla de login.");
        }
    }

    @FXML
    private void salir() {
        Platform.exit();
    }

    @FXML
    private void acercaDe() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Acerca de");
        info.setHeaderText("Proyecto POO");
        info.setContentText("Analisis de acciones y criptomonedas con login, base de datos MySQL, "
                + "analisis de archivos CSV e inteligencia artificial.\nProyecto de Programacion Orientada a Objetos.");
        info.showAndWait();
    }

    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    private void guardarConsulta(String ticker) {
        if (!Sesion.hayUsuario()) {
            return;
        }
        Consulta consulta = new Consulta(
                Sesion.getUsuarioActual().getId(),
                ticker,
                sDate.getValue(),
                eDate.getValue(),
                String.valueOf(choiceBox.getValue()));
        try {
            consultaDAO.guardar(consulta);
        } catch (SQLException ex) {
            System.out.println("No se pudo guardar la consulta: " + ex.getMessage());
        }
    }

    @FXML
    private void mostrarHistorial(ActionEvent e) {
        if (!Sesion.hayUsuario()) {
            return;
        }
        try {
            List<Consulta> consultas = consultaDAO.listarPorUsuario(Sesion.getUsuarioActual().getId());
            ListView<Consulta> lista = new ListView<>();
            lista.getItems().addAll(consultas);             // el listview usa tostring, que llama a describir
            lista.setPlaceholder(new Label("Todavia no has consultado ningun ticker."));

            Stage ventana = new Stage();
            ventana.setTitle("Historial de " + Sesion.getUsuarioActual().getNombreUsuario());
            ventana.setScene(new Scene(lista, 480, 400));
            ventana.show();
        } catch (SQLException ex) {
            new Alert(Alert.AlertType.ERROR, "No se pudo leer el historial: " + ex.getMessage()).show();
        }
    }
}
