package org.example.logic.bd;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * HERENCIA: una Consulta ES UNA Entidad (hereda el id).
 * Representa una fila de la tabla "consultas": un ticker que un usuario busco.
 */
public class Consulta extends Entidad {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final int usuarioId; // llave foranea: a que usuario pertenece
    private final String ticker;
    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;
    private final String intervalo;
    private final LocalDateTime fechaConsulta;

    // SOBRECARGA de constructores:

    // 1) Consulta nueva, que se va a guardar
    public Consulta(int usuarioId, String ticker, LocalDate fechaInicio, LocalDate fechaFin, String intervalo) {
        super();
        this.usuarioId = usuarioId;
        this.ticker = ticker;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.intervalo = intervalo;
        this.fechaConsulta = null;
    }

    // 2) Consulta leida de la base de datos
    public Consulta(int id, int usuarioId, String ticker, LocalDate fechaInicio, LocalDate fechaFin,
                    String intervalo, LocalDateTime fechaConsulta) {
        super(id);
        this.usuarioId = usuarioId;
        this.ticker = ticker;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.intervalo = intervalo;
        this.fechaConsulta = fechaConsulta;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public String getTicker() {
        return ticker;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public String getIntervalo() {
        return intervalo;
    }

    public LocalDateTime getFechaConsulta() {
        return fechaConsulta;
    }

    // Implementacion OBLIGATORIA del metodo abstracto de Entidad (distinta a la de Usuario)
    @Override
    public String describir() {
        String cuando = (fechaConsulta == null) ? "" : fechaConsulta.format(FORMATO) + "  ";
        return cuando + ticker + "  (" + fechaInicio + " a " + fechaFin + ", " + intervalo + ")";
    }
}
