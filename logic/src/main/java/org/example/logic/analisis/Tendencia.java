package org.example.logic.analisis;

public class Tendencia implements Indicador {               // recta de minimos cuadrados

    @Override
    public String getNombre() {
        return "Tendencia";
    }

    @Override
    public double[] calcular(double[] precios) {
        int n = precios.length;
        double[] resultado = new double[n];

        if (n < 2) {
            return precios;
        }

        double sumaX = 0, sumaY = 0, sumaXY = 0, sumaX2 = 0;
        for (int x = 0; x < n; x++) {
            sumaX = sumaX + x;
            sumaY = sumaY + precios[x];
            sumaXY = sumaXY + x * precios[x];
            sumaX2 = sumaX2 + x * x;
        }

        double b = (n * sumaXY - sumaX * sumaY) / (n * sumaX2 - sumaX * sumaX);
        double a = (sumaY - b * sumaX) / n;

        for (int x = 0; x < n; x++) {
            resultado[x] = a + b * x;
        }
        return resultado;
    }
}
