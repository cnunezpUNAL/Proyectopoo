package org.example.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        mostrarLogin(stage);
    }

    public static void mostrarLogin(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        stage.setMinWidth(0);
        stage.setMinHeight(0);
        stage.setTitle("myApp - Iniciar sesion");
        stage.setScene(new Scene(fxmlLoader.load()));
        stage.setResizable(false);
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
    }

    public static void mostrarPantallaPrincipal(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1920, 1080);
        stage.setResizable(true);
        stage.setTitle("myApp");
        stage.setScene(scene);
        stage.setMinWidth(1380);
        stage.setMinHeight(800);
        stage.setHeight(800);
        stage.setWidth(1380);
        stage.centerOnScreen();
        stage.show();
    }
}
