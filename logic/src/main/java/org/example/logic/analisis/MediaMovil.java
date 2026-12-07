package org.example.logic.analisis;

/**
 * IMPLEMENTS Indicador: la media movil es el promedio de los ultimos N precios.
 * Suaviza la grafica para ver mejor hacia donde va el precio.
 */
public class MediaMovil implements Indicador {

    private int dias; // cuantos precios se promedian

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
            // Al principio todavia no hay "dias" precios: se promedian los que haya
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
