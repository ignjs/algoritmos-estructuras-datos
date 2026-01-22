package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/**
 * PROBLEMA 4: Líderes en un Arreglo
 * Se te proporciona un arreglo arr de números enteros positivos. Tu tarea es 
 * encontrar todos los líderes en el arreglo. Un elemento se considera líder si 
 * es mayor o igual a todos los elementos a su derecha. El elemento que está 
 * más a la derecha siempre es un líder.
 */

import java.util.ArrayList;
import java.util.Collections;

public class arrayLeaders {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> leads = new ArrayList<>();
        int n = arr.length;
        int rightMax = arr[n - 1];
        leads.add(rightMax);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= rightMax) {
                rightMax = arr[i];
                leads.add(rightMax);
            }
        }
        Collections.reverse(leads);
        return leads;
    }
}

/*
 * Nota: Para encontrar los líderes en un arreglo de manera eficiente,
 * se puede iterar el arreglo desde el final hacia el principio,
 * manteniendo un seguimiento del valor máximo encontrado hasta el momento.
 * Cada vez que se encuentra un elemento que es mayor o igual que este
 * valor máximo, se considera un líder y se actualiza el valor máximo.
 * Este enfoque garantiza que cada elemento se evalúe solo una vez,
 * logrando una complejidad temporal de \(O(n)\).
 */
