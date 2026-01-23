package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

import java.util.Arrays;
/*
 * El Sr. Geek es un vendedor codicioso. Tiene un stock de ordenadores portátiles 
 * que incluye tanto ordenadores útiles como inútiles. Ahora quiere organizar una venta para 
 * liquidar su stock de ordenadores inútiles. Los precios de los ordenadores portátiles son arr[], 
 * cada uno de los cuales consta de números enteros positivos y negativos (-ve denota ordenadores 
 * inútiles). En un día, puede vender casi m portátiles. El Sr. Geek, un vendedor codicioso, quiere 
 * obtener el máximo beneficio de esta venta y vender los portátiles inútiles. Así que ayúdale a 
 * maximizar sus beneficios vendiendo los portátiles inútiles.
 */

public class maxProfit {
    public int maxProf(int[] arr, int m) {
        // 1. Ordenamos el arreglo.
        // Los precios más negativos quedarán al inicio (ej: -100, -50, -10, 5, 20)
        Arrays.sort(arr);

        int totalProfit = 0;
        int n = arr.length;

        // 2. Intentamos vender hasta m laptops
        for (int i = 0; i < m && i < n; i++) {
            // Solo nos interesan las laptops con precio negativo
            if (arr[i] < 0) {
                // Sumamos el valor absoluto (convertimos deuda en ganancia)
                totalProfit += Math.abs(arr[i]);
            } else {
                // Como está ordenado, si arr[i] >= 0, los siguientes también lo serán
                break;
            }
        }

        return totalProfit;
    }
}
/*
 * nota: La solución tiene una complejidad de tiempo de O(n log n) debido a la
 * ordenación del arreglo. La iteración posterior para calcular el beneficio
 * máximo tiene una complejidad de O(m), pero como m ≤ n, la complejidad
 * dominante es O(n log n). La complejidad espacial es O(1) ya que no se utiliza
 * espacio adicional significativo.
 */
