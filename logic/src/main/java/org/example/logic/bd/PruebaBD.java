package org.example.logic.bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PruebaBD {

    public static void main(String[] args) {
        try (Connection con = Conexion.conectar()) {
            System.out.println("Conexion exitosa a la base: " + con.getCatalog());
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
            System.out.println("Revisa que MySQL este encendido y que corriste database/esquema.sql");
            return;
        }

        try {
            Repositorio<Usuario> repoUsuarios = new UsuarioDAO();   // polimorfismo: variable de la interfaz, objeto del dao
            Repositorio<Consulta> repoConsultas = new ConsultaDAO();

            List<Entidad> todo = new ArrayList<>();
            todo.addAll(repoUsuarios.listar());
            todo.addAll(repoConsultas.listar());

            for (Entidad e : todo) {
                System.out.println(e.describir());
            }
            System.out.println("Total de filas: " + todo.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
