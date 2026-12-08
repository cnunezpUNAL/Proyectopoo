package org.example.logic.analisis;

public class MediaMovil implements Indicador {              // promedio de los ultimos n precios

    private int dias;

    public MediaMovil(int dias) {
        this.dias = dias;
    }

    @Override
    public String getNombre() {
        return "Media movil (" + dias + ")";
    }

    @Override
    public double[] calcular(double[] precios) {
        double[] resultado = new double[precios.length];

        for (int i = 0; i < precios.length; i++) {
            int inicio = Math.max(0, i - dias + 1);

            double suma = 0;
            for (int j = inicio; j <= i; j++) {
                suma = suma + precios[j];
            }
            resultado[i] = suma / (i - inicio + 1);
        }
        return resultado;
    }
}
