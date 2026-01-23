package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

import java.util.Arrays;

/*
* Dado un arreglo arr de enteros positivos, devuelve el producto mínimo posible de cualesquiera k 
* elementos del arreglo. Devuelve el resultado módulo $10^9 + 7$.
*/
public class minProd {
    public int minProduct(int[] arr, int k) {
        if (arr == null || arr.length == 0)
            return 0;

        // 1. Ajustar k por seguridad
        // Si nos piden multiplicar más elementos de los que tenemos,
        // usamos todos los disponibles (arr.length).
        int n = arr.length;
        int elementsToMultiply = Math.min(k, n);

        Arrays.sort(arr);

        long mod = 1000000007;
        long product = 1;

        // 2. Usamos elementsToMultiply en lugar de k directamente
        for (int i = 0; i < elementsToMultiply; i++) {
            product = (product * (arr[i] % mod)) % mod;
        }

        return (int) product;
    }
}

/*
* Nota: La solución tiene una complejidad de tiempo de O(n log n) debido a la ordenación del arreglo.
* La complejidad espacial es O(1) si no consideramos el espacio utilizado por la ordenación.
*/
