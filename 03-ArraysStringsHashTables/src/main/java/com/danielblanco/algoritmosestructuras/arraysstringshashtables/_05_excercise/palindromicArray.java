package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
 * Dado un arreglo de enteros, devuelve true si todos los elementos son palindrómicos.
 */
public class palindromicArray {
    public static boolean isPalinArray(int[] arr) {
        if (arr.length == 0)
            return false;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            String str = String.valueOf(arr[i]);
            StringBuilder sb = new StringBuilder(str);
            sb.reverse();
            if (str.equals(sb.toString()))
                count++;
        }
        return count == arr.length ? true : false;
    }
}
/*
 * Nota: La solución tiene una complejidad de tiempo de O(n * m),
 * donde n es el número de elementos en el arreglo y m es el número
 * de dígitos en el número más grande (debido a la conversión a cadena y reversa).
 * La complejidad espacial es O(m) debido al almacenamiento temporal
 * de las cadenas invertidas.
 */
