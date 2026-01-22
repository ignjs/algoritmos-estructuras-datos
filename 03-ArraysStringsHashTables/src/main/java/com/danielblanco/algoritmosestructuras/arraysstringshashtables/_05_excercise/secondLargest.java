package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
 * Enunciado:
 * Dado un arreglo de números enteros distintos, encuentra el segundo número más grande en el arreglo.
 */
public class secondLargest {
    public int getSecondLargest(int[] arr) {
        int max = 0;
        int secondMax = 0;
        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }
        return secondMax;
    }
}

/*
 * Nota: Para encontrar el segundo número más grande en un arreglo de números
 * enteros distintos,
 * se puede mantener un seguimiento tanto del número máximo como del segundo
 * máximo mientras se
 * itera a través del arreglo. Cada vez que se encuentra un nuevo número máximo,
 * el valor del
 * segundo máximo se actualiza al valor anterior del máximo. Si se encuentra un
 * número que es
 * mayor que el segundo máximo pero menor que el máximo, entonces se actualiza
 * el segundo máximo.
 */
