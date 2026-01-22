package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

import java.util.HashMap;
import java.util.Map;

/*
 * Dado un arreglo de enteros y un entero k, encuentra la longitud del subarreglo
 * continuo más largo cuya suma sea igual a k.
 */
public class longestSubArrrayWithK {
    public int longestSubarray(int[] arr, int k) {
        Map<Integer, Integer> mapa = new HashMap<>();
        int currentSum = 0;
        int maxlength = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            if (currentSum == k) {
                maxlength = i + 1;
            }
            // Calculamos qué suma necesitamos haber visto antes para completar k
            int remaining = currentSum - k;

            // Si ya vimos esa suma antes, calculamos la distancia
            if (mapa.containsKey(remaining)) {
                int len = i - mapa.get(remaining);
                maxlength = Math.max(maxlength, len);
            }

            // IMPORTANTE: Solo guardamos la suma si es la PRIMERA vez que aparece.
            // Esto garantiza que el subarreglo sea el más largo posible.
            if (!mapa.containsKey(currentSum)) {
                mapa.put(currentSum, i);
            }
        }
        return maxlength;
    }   
}

/*
 * Imagina que estás caminando por un sendero y llevas una mochila que puede
 * medir la suma de los objetos que has recogido hasta ahora.
 * 
 * Cada vez que recoges un objeto (un número en el arreglo), lo añades a tu
 * mochila (sumas al currentSum).
 * 
 * Quieres encontrar el tramo más largo del sendero donde la suma de los objetos
 * en tu mochila sea exactamente k.
 * 
 * Para hacerlo, llevas un mapa donde apuntas en qué momento (índice) viste
 * cada suma total en tu mochila.
 * 
 * Cada vez que añades un nuevo objeto, verificas si hay una suma anterior en
 * tu mapa que, si la restas de la suma actual, te dé k.
 * 
 * Si encuentras esa suma anterior, significa que el tramo entre ese momento y
 * ahora tiene una suma de k, y verificas si es el tramo más largo que has
 * encontrado hasta ahora.
 * 
 * Además, solo apuntas la primera vez que ves una suma total para asegurarte
 * de que estás considerando el tramo más largo posible.
 */