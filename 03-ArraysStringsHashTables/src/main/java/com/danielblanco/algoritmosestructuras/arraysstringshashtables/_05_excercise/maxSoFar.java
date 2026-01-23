package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/* 
 * Dado un arreglo de enteros arr[], cuenta el número de elementos que son mayores 
 * que todos los elementos a su izquierda.
 * El primer elemento siempre se cuenta ya que no tiene elementos a su izquierda.
 */
public class maxSoFar {
    public int countElements(int[] arr) {
        // Si el arreglo está vacío
        if (arr == null || arr.length == 0)
            return 0;

        // El primer elemento siempre cuenta
        int count = 1;
        // Llevamos registro del máximo valor encontrado hasta el momento
        int maxSoFar = arr[0];

        // Empezamos desde el segundo elemento (índice 1)
        for (int i = 1; i < arr.length; i++) {
            // Si el elemento actual es mayor que TODO lo anterior (o sea, mayor que el
            // máximo)
            if (arr[i] > maxSoFar) {
                count++;
                // Actualizamos el nuevo máximo
                maxSoFar = arr[i];
            }
        }

        return count;
    }
}
/*
 * Nota: La solución tiene una complejidad de tiempo de O(n), donde n es el
 * número
 * de elementos en el arreglo. La complejidad espacial es O(1) ya que no se
 * utiliza
 * espacio adicional que dependa del tamaño de la entrada.
 */