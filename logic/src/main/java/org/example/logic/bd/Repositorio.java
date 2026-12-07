package org.example.logic.bd;

import java.sql.SQLException;
import java.util.List;

/**
 * INTERFAZ: es un contrato. Dice QUE debe saber hacer un repositorio, pero no COMO.
 * Toda clase que haga "implements Repositorio" esta obligada a escribir estos metodos.
 *
 * La <T> significa "un tipo cualquiera": UsuarioDAO la usa con Usuario
 * y ConsultaDAO la usa con Consulta.
 */
public interface Repositorio<T> {

    /** Guarda un objeto como una fila nueva de la tabla. */
    void guardar(T objeto) throws SQLException;

    /** Devuelve todas las filas de la tabla como objetos. */
    List<T> listar() throws SQLException;
}
