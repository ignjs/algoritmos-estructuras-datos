package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/* 
 * Se te proporciona un arreglo arr[] de números no negativos. Cada número indica la cantidad máxima de pasos que puedes saltar hacia adelante desde esa posición.
 * Por ejemplo:
 * Si arr[i] = 3, puedes saltar a la posición i + 1, i + 2 o i + 3 desde la posición i.
 * Si arr[i] = 0, no puedes saltar hacia adelante desde esa posición.
 * Tu tarea es encontrar el número mínimo de saltos necesarios para moverte desde la primera posición del arreglo hasta la última.
 * Nota: Devuelve -1 si no es posible llegar al final del arreglo.
 */
public class minimumJumps {
    public int minJumps(int[] arr) {

        int size = arr.length;
        if (size <= 1)
            return 0;
        if (arr[0] == 0)
            return -1;

        long jump = 0;
        long maxRange = 0;
        long actualJumpLimit = 0;

        for (int i = 0; i < size - 1; i++) {
            maxRange = Math.max(maxRange, i + arr[i]);
            if (i == actualJumpLimit) {
                jump = jump + 1;
                actualJumpLimit = maxRange;
                if (maxRange >= size - 1) {
                    return (int) (jump);
                }
            }
            if (i >= maxRange) {
                return -1;
            }
        }
        return -1;
    }
}

/*
 * Nota: Para resolver este problema de manera eficiente,
 * se utiliza un enfoque de recorrido lineal que mantiene
 * un seguimiento del alcance máximo que se puede alcanzar
 * en cada paso y el límite del salto actual. Cada vez que
 * se alcanza el límite del salto actual, se incrementa
 * el contador de saltos y se actualiza el límite al
 * alcance máximo calculado hasta ese punto. Esto permite
 * determinar el número mínimo de saltos necesarios para
 * llegar al final del arreglo con una complejidad temporal
 * de \(O(n)\).
 */
