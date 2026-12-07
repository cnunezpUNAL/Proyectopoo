package org.example.logic.bd;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de la tabla "consultas".
 * IMPLEMENTS: cumple el mismo contrato que UsuarioDAO (Repositorio), pero para Consulta.
 * Mismo metodo (guardar, listar...), distinto SQL: eso es POLIMORFISMO.
 */
public class ConsultaDAO implements Repositorio<Consulta> {

    @Override
    public void guardar(Consulta consulta) throws SQLException {
        String sql = "INSERT INTO consultas (usuario_id, ticker, fecha_inicio, fecha_fin, intervalo) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, consulta.getUsuarioId());
            ps.setString(2, consulta.getTicker());
            ps.setDate(3, consulta.getFechaInicio() == null ? null : Date.valueOf(consulta.getFechaInicio()));
            ps.setDate(4, consulta.getFechaFin() == null ? null : Date.valueOf(consulta.getFechaFin()));
            ps.setString(5, consulta.getIntervalo());
            ps.executeUpdate();

            try (ResultSet llaves = ps.getGeneratedKeys()) {
                if (llaves.next()) {
                    consulta.setId(llaves.getInt(1));
                }
            }
        }
    }

    @Override
    public Consulta buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM consultas WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? crearDesdeFila(rs) : null;
            }
        }
    }

    @Override
    public List<Consulta> listar() throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM consultas ORDER BY fecha_consulta DESC")) {
            while (rs.next()) {
                lista.add(crearDesdeFila(rs));
            }
        }
        return lista;
    }

    /** Metodo propio: solo las consultas de un usuario (aqui se usa la llave foranea). */
    public List<Consulta> listarPorUsuario(int usuarioId) throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consultas WHERE usuario_id = ? ORDER BY fecha_consulta DESC";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(crearDesdeFila(rs));
                }
            }
        }
        return lista;
    }

    private Consulta crearDesdeFila(ResultSet rs) throws SQLException {
        Date inicio = rs.getDate("fecha_inicio");
        Date fin = rs.getDate("fecha_fin");
        Timestamp cuando = rs.getTimestamp("fecha_consulta");
        return new Consulta(
                rs.getInt("id"),
                rs.getInt("usuario_id"),
                rs.getString("ticker"),
                inicio == null ? null : inicio.toLocalDate(),
                fin == null ? null : fin.toLocalDate(),
                rs.getString("intervalo"),
                cuando == null ? null : cuando.toLocalDateTime());
    }
}
