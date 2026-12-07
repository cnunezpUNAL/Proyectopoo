package org.example.logic.bd;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de la tabla "consultas".
 * IMPLEMENTS: cumple el mismo contrato que UsuarioDAO (Repositorio), pero para Consulta.
 * Mismos metodos (guardar, listar), distinto SQL por dentro: eso es POLIMORFISMO.
 */
public class ConsultaDAO implements Repositorio<Consulta> {

    @Override
    public void guardar(Consulta consulta) throws SQLException {
        try (Connection con = Conexion.conectar()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO consultas (usuario_id, ticker, fecha_inicio, fecha_fin, intervalo) VALUES (?, ?, ?, ?, ?)");
            ps.setInt(1, consulta.getUsuarioId());
            ps.setString(2, consulta.getTicker());
            ps.setDate(3, Date.valueOf(consulta.getFechaInicio()));
            ps.setDate(4, Date.valueOf(consulta.getFechaFin()));
            ps.setString(5, consulta.getIntervalo());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Consulta> listar() throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar()) {
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM consultas ORDER BY id DESC");
            while (rs.next()) {
                lista.add(crearConsulta(rs));
            }
        }
        return lista;
    }

    /** Metodo propio: solo las consultas de un usuario (aqui se usa la llave foranea). */
    public List<Consulta> listarPorUsuario(int usuarioId) throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar()) {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM consultas WHERE usuario_id = ? ORDER BY id DESC");
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(crearConsulta(rs));
            }
        }
        return lista;
    }

    // Convierte la fila actual del ResultSet en un objeto Consulta
    private Consulta crearConsulta(ResultSet rs) throws SQLException {
        return new Consulta(
                rs.getInt("id"),
                rs.getInt("usuario_id"),
                rs.getString("ticker"),
                rs.getDate("fecha_inicio").toLocalDate(),
                rs.getDate("fecha_fin").toLocalDate(),
                rs.getString("intervalo"));
    }
}
