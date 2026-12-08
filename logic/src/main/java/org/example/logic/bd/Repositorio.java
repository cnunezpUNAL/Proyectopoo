package org.example.logic.bd;

import java.sql.SQLException;
import java.util.List;

public interface Repositorio<T> {                           // interfaz generica: guardar y listar cualquier tipo t

    void guardar(T objeto) throws SQLException;

    List<T> listar() throws SQLException;
}
