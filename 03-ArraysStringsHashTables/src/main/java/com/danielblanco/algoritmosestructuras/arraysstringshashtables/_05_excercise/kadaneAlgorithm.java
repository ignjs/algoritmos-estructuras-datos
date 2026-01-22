package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
 * Enunciado:
 * Implementa el Algoritmo de Kadane para encontrar la suma máxima de una subarreglo contiguo dentro de un arreglo unidimensional de números enteros.
 */
public class kadaneAlgorithm {

    int maxSubarraySum(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int endingHere = 0;
        for (int num : arr) {
            maxSum = Math.max(maxSum, endingHere + num);
            endingHere = Math.max(endingHere + num, 0);
        }
        return maxSum;
    }
}

/*
 * Nota: ara resolver este problema de manera eficiente,
 * se utiliza el Algoritmo de Kadane. Este algoritmo permite
 * encontrar la suma máxima de un subarreglo contiguo en un solo recorrido,
 * logrando una complejidad temporal de \(O(n)\).
 */
