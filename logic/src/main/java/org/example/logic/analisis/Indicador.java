package org.example.logic.analisis;

/**
 * INTERFAZ: un indicador recibe los precios de una accion y devuelve
 * una nueva serie de valores para dibujar encima de la grafica.
 *
 * Cada clase que la implemente calcula a su manera (POLIMORFISMO):
 * la grafica solo llama a calcular() sin saber cual indicador es.
 */
public interface Indicador {

    /** Nombre que aparece en la leyenda de la grafica. */
    String getNombre();

    /** Recibe los precios (del mas viejo al mas nuevo) y devuelve un valor por cada precio. */
    double[] calcular(double[] precios);
}
