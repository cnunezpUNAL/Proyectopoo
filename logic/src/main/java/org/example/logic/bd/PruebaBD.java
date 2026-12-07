package org.example.logic.bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Probador por consola (como TesterConexion y PruebaMySQL del PDF de clase).
 * En IntelliJ: clic en el boton verde junto a main para comprobar que MySQL responde.
 */
public class PruebaBD {

    public static void main(String[] args) {
        // 1- Probar la conexion
        try (Connection con = Conexion.conectar()) {
            System.out.println("Conexion exitosa a la base: " + con.getCatalog());
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
            System.out.println("Revisa que MySQL este encendido y que corriste database/esquema.sql");
            return;
        }

        try {
            // 2- POLIMORFISMO CON INTERFAZ: la variable es del tipo de la interfaz (Repositorio),
            //    el objeto real es un DAO concreto.
            Repositorio<Usuario> repoUsuarios = new UsuarioDAO();
            Repositorio<Consulta> repoConsultas = new ConsultaDAO();

            // 3- POLIMORFISMO CON HERENCIA: una sola lista de Entidad con usuarios Y consultas.
            List<Entidad> todo = new ArrayList<>();
            todo.addAll(repoUsuarios.listar());
            todo.addAll(repoConsultas.listar());

            // describir() se ejecuta segun la clase real de cada objeto
            for (Entidad e : todo) {
                System.out.println(e.describir());
            }
            System.out.println("Total de filas: " + todo.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
