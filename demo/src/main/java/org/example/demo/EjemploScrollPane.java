package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class EjemploScrollPane {
    @FXML
    private VBox vbox;

    @FXML
    private Button button;


    @FXML
    private void toscroll(ActionEvent e){
             AnchorPane pane = new AnchorPane();
             Label label = new Label();
             label.setText("hola");
             pane.getChildren().add(label);
             Button nodo1 =  (Button)(e.getSource());
             AnchorPane nodo = (AnchorPane)(nodo1.getParent());
             VBox vb = (VBox)nodo.getParent();
             vb.getChildren().add(pane);
    }


}