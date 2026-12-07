package org.example.logic.analisis;

/**
 * IMPLEMENTS Indicador: linea de tendencia (regresion lineal).
 * Busca la recta y = a + b*x que mas se acerca a todos los precios
 * (metodo de minimos cuadrados). Si b > 0 el precio tiende a subir; si b < 0, a bajar.
 */
public class Tendencia implements Indicador {

    @Override
    public String getNombre() {
        return "Tendencia";
    }

    @Override
    public double[] calcular(double[] precios) {
        int n = precios.length;
        double[] resultado = new double[n];

        if (n < 2) { // con un solo punto no hay recta
            return precios;
        }

        // x = 0, 1, 2, ... (posicion del precio)   y = precio
        double sumaX = 0, sumaY = 0, sumaXY = 0, sumaX2 = 0;
        for (int x = 0; x < n; x++) {
            sumaX = sumaX + x;
            sumaY = sumaY + precios[x];
            sumaXY = sumaXY + x * precios[x];
            sumaX2 = sumaX2 + x * x;
        }

        // Formulas de minimos cuadrados
        double b = (n * sumaXY - sumaX * sumaY) / (n * sumaX2 - sumaX * sumaX); // pendiente
        double a = (sumaY - b * sumaX) / n;                                      // corte con el eje y

        for (int x = 0; x < n; x++) {
            resultado[x] = a + b * x;
        }
        return resultado;
    }
}
