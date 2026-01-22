package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
 * Dado un arreglo arr[], encuentra el elemento mayoritario. 
 * El elemento mayoritario es aquel que aparece más de $n/2$ veces 
 * (donde $n$ es el tamaño del arreglo). Si no existe tal elemento, devuelve -1.
*/
public class majorityElement {
    int majorityElements(int arr[]) {
        int n = arr.length;
        if (n == 0)
            return -1;

        // Fase 1: Identificar candidato
        int candidate = arr[0];
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    candidate = arr[i];
                    count = 1;
                }
            }
        }

        // Fase 2: Verificación (Aquí aplicamos tu observación)
        int actualCount = 0;
        for (int num : arr) {
            if (num == candidate) {
                actualCount++;
            }
        }

        // Retornar el candidato si cumple el > n/2, de lo contrario -1
        return (actualCount > n / 2) ? candidate : -1;
    }
}

/*
 * nota: El algoritmo de Boyer-Moore para encontrar el elemento mayoritario
 * tiene dos fases:
 * 1. Identificación del candidato: Recorremos el arreglo manteniendo un
 * contador.
 * Cuando encontramos un elemento igual al candidato actual, incrementamos el
 * contador.
 * Si encontramos un elemento diferente, decrementamos el contador.
 * Si el contador llega a cero, cambiamos el candidato al elemento actual y
 * reiniciamos el contador a uno.
 * 2. Verificación: Después de identificar un candidato, hacemos un segundo
 * recorrido para contar cuántas veces aparece en el arreglo.
 * Si aparece más de n/2 veces, es el elemento mayoritario; de lo contrario, no
 * existe tal elemento.
 */