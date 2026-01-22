package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
 * Enunciado:
 * Se te proporciona un arreglo arr[] de tamaño n - 1 que contiene números enteros distintos 
 * en el rango del 1 al n (inclusive). Este arreglo representa una permutación de los enteros del 1 
 * al n con un elemento faltante. Tu tarea es identificar y devolver el elemento faltante.
 */
public class missingArray {
    int missingNum(int arr[]) {
        long size = arr.length;
        long n = size + 1;
        long expectedResult = n * (n + 1) / 2;
        long realResult = 0;
        for (int num : arr) {
            realResult += num;
        }
        return (int) (expectedResult - realResult);
    }
}

/*
 * Nota: Para encontrar un número faltante en un rango de \(1\) a \(n\) de forma
 * eficiente, se utiliza la Suma de Gauss. La lógica es: calcular cuánto debería
 * sumar la serie completa y restarle lo que suma el arreglo actual. 
 * La fórmula de la Suma de Gauss para los primeros \(n\) números naturales es
 * \(n \times (n + 1) / 2\). Al restar la suma real del arreglo de esta suma
 * esperada, obtenemos el número faltante.
 */