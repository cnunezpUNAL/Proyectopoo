package org.example.logic.bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Probador por consola (como TesterConexion y PruebaMySQL del PDF).
 * En IntelliJ: clic en el boton verde junto a main para comprobar que MySQL responde.
 */
public class PruebaBD {

    public static void main(String[] args) {
        // 1- Probar la conexion
        try (Connection con = Conexion.conectar()) {
            System.out.println("Conexion exitosa a " + con.getMetaData().getURL());
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
            System.out.println("Revisa que MySQL este encendido (XAMPP > Start) y que corriste database/esquema.sql");
            return;
        }

        // 2- POLIMORFISMO: las variables son del tipo de la INTERFAZ,
        //    los objetos reales son DAOs distintos.
        Repositorio<Usuario> usuarios = new UsuarioDAO();
        Repositorio<Consulta> consultas = new ConsultaDAO();

        // El mismo metodo imprimirTodo sirve para ambos
        imprimirTodo("USUARIOS", usuarios);
        imprimirTodo("CONSULTAS", consultas);
    }

    /**
     * Recibe CUALQUIER Repositorio. No sabe si es de usuarios o de consultas:
     * llama a listar() y a describir(), y cada objeto responde a su manera.
     */
    private static void imprimirTodo(String titulo, Repositorio<? extends Entidad> repositorio) {
        System.out.println("\n--- " + titulo + " ---");
        try {
            List<? extends Entidad> filas = repositorio.listar();
            if (filas.isEmpty()) {
                System.out.println("(vacio)");
            }
            for (Entidad fila : filas) {
                System.out.println(fila.describir());
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
