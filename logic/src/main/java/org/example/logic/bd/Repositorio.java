package org.example.logic.bd;

import java.sql.SQLException;
import java.util.List;

/**
 * INTERFAZ: es un contrato. Dice QUE debe saber hacer un repositorio, pero no COMO.
 * Cada clase que haga "implements Repositorio" esta obligada a escribir estos metodos.
 *
 * Es GENERICA (<T>): la misma interfaz sirve para Usuario, Consulta o cualquier
 * otra clase que herede de Entidad.
 */
public interface Repositorio<T extends Entidad> {

    /** Inserta la entidad en la base de datos y le asigna el id generado. */
    void guardar(T entidad) throws SQLException;

    /** Busca por id. Devuelve null si no existe. */
    T buscarPorId(int id) throws SQLException;

    /** Devuelve todas las filas de la tabla. */
    List<T> listar() throws SQLException;
}
