package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

import java.util.ArrayList;
import java.util.Arrays;

/*
 * Dado un arreglo arr[] de tamaño n, que contiene elementos en el rango
 * de 1 a n, donde cada elemento aparece como máximo dos veces, devuelve un 
 * arreglo con todos los enteros que aparecen dos veces. Puedes devolver los 
 * elementos en cualquier orden." 
*/

public class arraysDuplicates {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> twice = new ArrayList<>();
        Arrays.sort(arr);
        int val = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == val) {
                twice.add(arr[i]);
            } else {
                val = arr[i];
            }
        }
        return twice;
    }
}
