package org.example.logic.bd;

import java.time.LocalDate;

/**
 * HERENCIA: una Consulta ES UNA Entidad (hereda el id).
 * Representa una fila de la tabla "consultas": un ticker que un usuario busco.
 */
public class Consulta extends Entidad {

    private int usuarioId; // llave foranea: a que usuario pertenece
    private String ticker;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String intervalo;

    // SOBRECARGA de constructores:

    // 1) Consulta nueva, que se va a guardar (todavia sin id)
    public Consulta(int usuarioId, String ticker, LocalDate fechaInicio, LocalDate fechaFin, String intervalo) {
        this(0, usuarioId, ticker, fechaInicio, fechaFin, intervalo);
    }

    // 2) Consulta leida de la base de datos
    public Consulta(int id, int usuarioId, String ticker, LocalDate fechaInicio, LocalDate fechaFin, String intervalo) {
        super(id);
        this.usuarioId = usuarioId;
        this.ticker = ticker;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.intervalo = intervalo;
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

    // Implementacion OBLIGATORIA del metodo abstracto (distinta a la de Usuario)
    @Override
    public String describir() {
        return ticker + "  del " + fechaInicio + " al " + fechaFin + "  (" + intervalo + ")";
    }
}
