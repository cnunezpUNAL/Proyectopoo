package org.example.gui;

import com.twelvedata.client.model.IntervalEnum;
import com.twelvedata.client.model.TimeSeriesItem;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;
import javafx.stage.Popup;
import javafx.stage.Stage;
import org.example.logic.Crypto;
import org.example.logic.Product;
import org.example.logic.Stock;
import org.example.logic.Wrapper.Https;
import org.example.logic.analisis.Indicador;
import org.example.logic.analisis.MediaMovil;
import org.example.logic.analisis.Tendencia;
import org.example.logic.bd.Consulta;
import org.example.logic.bd.ConsultaDAO;
import org.example.logic.bd.Sesion;

import java.io.IOException;
import java.lang.Math;
import java.net.http.HttpResponse;
import java.sql.SQLException;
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
        double t =-(Math.PI);
        for( int i = 0; i < 100; i++ ){
            t=t+0.1;
            series.getData().add(new XYChart.Data(String.valueOf(t), f(t)));
            if(t==Math.round(t)){
            series2.getData().add(new XYChart.Data(String.valueOf(t), g(t)));}
        }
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
    // ---------------- Own Analysis: indicadores sobre la grafica ----------------

    // POLIMORFISMO: un arreglo del tipo de la INTERFAZ con objetos de clases distintas
    private Indicador[] indicadores = { new MediaMovil(5), new Tendencia() };

    // Datos de la ultima busqueda (del mas viejo al mas nuevo), para calcular los indicadores
    private String[] fechas = new String[0];
    private double[] precios = new double[0];

    // Boton "Own Analysis": si esta presionado dibuja los indicadores, si no los quita
    @FXML
    private void changescene(ActionEvent e){
        if (precios.length == 0) { // todavia no se ha buscado ningun ticker
            return;
        }
        if (changeScene.isSelected()) {
            dibujarIndicadores();
        } else {
            quitarIndicadores();
        }
    }

    private void dibujarIndicadores() {
        quitarIndicadores();
        for (Indicador indicador : indicadores) {
            // Aqui no sabemos si es MediaMovil o Tendencia: cada uno calcula a su manera
            double[] valores = indicador.calcular(precios);

            XYChart.Series<String, Number> serie = new XYChart.Series<>();
            serie.setName(indicador.getNombre());
            for (int i = 0; i < valores.length; i++) {
                serie.getData().add(new XYChart.Data<>(fechas[i], valores[i]));
            }
            lineChart.getData().add(serie);

            // Ocultar los puntos para que se vea solo la linea
            for (XYChart.Data<String, Number> punto : serie.getData()) {
                if (punto.getNode() != null) {
                    punto.getNode().setVisible(false);
                }
            }
        }
    }

    // Deja en la grafica solo la primera serie (el precio)
    private void quitarIndicadores() {
        while (lineChart.getData().size() > 1) {
            lineChart.getData().remove(1);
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
                // POLIMORFISMO: la variable es del tipo de la clase PADRE (Product),
                // el objeto real es una accion o una criptomoneda segun lo que se escribio.
                Product producto;
                if (label.getText().contains("/")) { // ej: BTC/USD
                    producto = new Crypto(label.getText());
                } else {                              // ej: AAPL
                    producto = new Stock(label.getText());
                }
                List<TimeSeriesItem> list = producto.history(sDate.getValue().atTime(LocalTime.of(9,30)).toString(),eDate.getValue().atTime(LocalTime.of(16,0)).toString(),(IntervalEnum) choiceBox.getValue());
                if (list == null || list.isEmpty()) {
                    mostrarError("No hay datos de " + label.getText() + " para esas fechas. Prueba un rango mas amplio.");
                    return;
                }
                lineChart.getData().clear();
                CategoryAxis xaxis = (CategoryAxis) lineChart.getXAxis();//Debug candidate
                xaxis.getCategories().clear();//D
                XYChart.Series series = new XYChart.Series();
                double min= Double.parseDouble(list.getFirst().getClose());
                double max= Double.parseDouble(list.getFirst().getClose());
                int num = xticksetter(list.size());
                fechas = new String[list.size()];
                precios = new double[list.size()];
                int k = 0;
                for (int i = list.size()-1; i >=0; i--){
                    TimeSeriesItem item = list.get(i);
                    min = (Double.parseDouble(item.getClose())<min)? Double.parseDouble(item.getClose()): min;
                    max = (Double.parseDouble(item.getClose())>max)? Double.parseDouble(item.getClose()): max;
                    series.getData().add(new XYChart.Data(item.getDatetime().substring(0,item.getDatetime().lastIndexOf(":")), Double.parseDouble(item.getClose())));
                    // se guardan para los indicadores de "Own Analysis"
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
                // getTipo() responde "Accion" o "Criptomoneda" segun la clase real del objeto
                lineChart.setTitle(producto.getName() + " (" + producto.getTipo() + ")");
                lineChart.setOpacity(1);
                guardarConsulta(producto.getTicker());
                if (changeScene.isSelected()) {
                    dibujarIndicadores();
                }

            } catch (Exception e) {
                mostrarError("No se pudo buscar " + label.getText() + ". Revisa que el ticker este bien escrito y que tengas internet.");
            }
        }
    }

    // Muestra una ventanita de error
    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // ---------------- Cerrar sesion y menu ----------------

    // Boton "Cerrar sesion": olvida al usuario y vuelve a la pantalla de login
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

    // Menu File > Close: cierra la aplicacion
    @FXML
    private void salir() {
        Platform.exit();
    }

    // Menu Help > About: informacion del proyecto
    @FXML
    private void acercaDe() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Acerca de");
        info.setHeaderText("Proyecto POO");
        info.setContentText("Analisis de acciones y criptomonedas con login, base de datos MySQL "
                + "e inteligencia artificial.\nProyecto de Programacion Orientada a Objetos.");
        info.showAndWait();
    }

    // ---------------- Base de datos: historial de consultas ----------------

    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    // Guarda en la tabla "consultas" lo que el usuario en sesion acaba de buscar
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

    // Boton "Mi historial": abre una ventana con las consultas del usuario
    @FXML
    private void mostrarHistorial(ActionEvent e) {
        if (!Sesion.hayUsuario()) {
            return;
        }
        try {
            List<Consulta> consultas = consultaDAO.listarPorUsuario(Sesion.getUsuarioActual().getId());
            // El ListView muestra cada objeto con toString(), que llama a describir() (polimorfismo)
            ListView<Consulta> lista = new ListView<>();
            lista.getItems().addAll(consultas);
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
