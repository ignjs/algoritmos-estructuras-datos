package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

import java.util.ArrayList;

/*
* Dado un arreglo arr[] que contiene solo enteros no negativos, 
* tu tarea es encontrar un subarreglo continuo (una secuencia contigua de elementos) 
* cuya suma sea igual a un valor específico target. Debes devolver los índices basados en 1 
* del elemento más a la izquierda y más a la derecha de este subarreglo. Debes encontrar el 
* primer subarreglo que cumpla con la condición. Si no existe, devuelve [-1]." 
*/

public class indexOfSumArraySum {
    public static ArrayList<Integer> subarraySum(int[] arr, int target) {
        
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;
        int start = 0;
        long currentSum = 0;

        for (int end = 0; end < n; end++) {
            // Añadimos el elemento actual a la suma
            currentSum += arr[end];

            // Mientras la suma sea mayor al target, restamos el inicio
            while (currentSum > target && start < end) {
                currentSum -= arr[start];
                start++;
            }

            // Si encontramos el target
            if (currentSum == target) {
                result.add(start + 1); // +1 por índices basados en 1
                result.add(end + 1);
                return result;
            }
        }

        // Si no se encontró ningún subarreglo
        result.add(-1);
        return result;
    }

}
