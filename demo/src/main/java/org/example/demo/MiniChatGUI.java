package org.example.demo;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MiniChatGUI extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MiniChatGUI.class.getResource("hello-view.fxml"));
        ScrollPane root = new ScrollPane();
        stage.setTitle("Mini Chat");
        stage.setScene(new Scene(fxmlLoader.load(),600,400));
        stage.show();
    }
}