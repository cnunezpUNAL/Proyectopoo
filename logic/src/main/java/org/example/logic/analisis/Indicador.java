package org.example.logic.analisis;

public interface Indicador {                                // interfaz: dice que metodos debe tener un indicador

    String getNombre();

    double[] calcular(double[] precios);
}
