package org.example.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.logic.bd.CredencialesInvalidasException;
import org.example.logic.bd.ServicioLogin;
import org.example.logic.bd.Usuario;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Controlador de login-view.fxml.
 * Solo se encarga de la pantalla: las reglas del login estan en ServicioLogin (modulo logic).
 */
public class LoginController {

    @FXML
    private TextField usuarioField;

    @FXML
    private PasswordField contrasenaField;

    @FXML
    private Label mensaje;

    private final ServicioLogin servicioLogin = new ServicioLogin();

    @FXML
    private void ingresar(ActionEvent event) {
        try {
            servicioLogin.iniciarSesion(usuarioField.getText(), contrasenaField.getText());
            // Login correcto: cambiamos esta misma ventana a la pantalla principal
            Stage ventana = (Stage) ((Node) event.getSource()).getScene().getWindow();
            HelloApplication.mostrarPantallaPrincipal(ventana);
        } catch (CredencialesInvalidasException e) {
            // Error "esperado" del login (clase de excepcion propia)
            mostrarError(e.getMessage());
            contrasenaField.clear();
        } catch (SQLException e) {
            // Error de la base de datos (MySQL apagado, tabla inexistente, etc.)
            mostrarError("No se pudo conectar a la base de datos. Esta MySQL encendido?");
            e.printStackTrace();
        } catch (IOException e) {
            mostrarError("No se pudo abrir la pantalla principal.");
            e.printStackTrace();
        }
    }

    @FXML
    private void registrar(ActionEvent event) {
        try {
            Usuario nuevo = servicioLogin.registrar(usuarioField.getText(), contrasenaField.getText());
            mostrarExito("Usuario '" + nuevo.getNombreUsuario() + "' creado. Ahora presiona Ingresar.");
        } catch (CredencialesInvalidasException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("No se pudo conectar a la base de datos. Esta MySQL encendido?");
            e.printStackTrace();
        }
    }

    private void mostrarError(String texto) {
        mensaje.setStyle("-fx-text-fill: #c0392b;");
        mensaje.setText(texto);
    }

    private void mostrarExito(String texto) {
        mensaje.setStyle("-fx-text-fill: #1e8449;");
        mensaje.setText(texto);
    }
}
