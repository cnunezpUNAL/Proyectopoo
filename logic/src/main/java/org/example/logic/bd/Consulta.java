package org.example.logic.bd;

import java.time.LocalDate;

public class Consulta extends Entidad {                     // herencia: hereda el id de entidad

    private int usuarioId;
    private String ticker;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String intervalo;

    public Consulta(int usuarioId, String ticker, LocalDate fechaInicio, LocalDate fechaFin, String intervalo) {
        this(0, usuarioId, ticker, fechaInicio, fechaFin, intervalo);
    }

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

    @Override
    public String describir() {
        return ticker + "  del " + fechaInicio + " al " + fechaFin + "  (" + intervalo + ")";
    }
}
