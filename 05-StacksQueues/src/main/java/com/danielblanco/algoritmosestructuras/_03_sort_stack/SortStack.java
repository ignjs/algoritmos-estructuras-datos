package com.danielblanco.algoritmosestructuras._03_sort_stack;

import java.util.Deque;

/*
 * Ordena un Stack de forma que los elementos más pequeños queden en el tope del Stack.
 * Puedes usar un Stack adicional, pero no está permitido copiar los elementos a otra
 * estructura de datos.
 *
 * Ejemplo:
 *  Input: (tope) 5->1->4->2
 *  Output: (tope) 1->2->4->5
 */
public class SortStack {

  public Deque<Integer> sort(Deque<Integer> stack) {

    /*
     * la idea es usar un segundo stack para ir almacenando los elementos
     * en orden. Sacamos cada elemento del stack original y lo comparamos
     * con el tope del stack ordenado. Si el elemento es menor que el tope
     * del stack ordenado, lo apilamos directamente. Si es mayor, vamos
     * desapilando elementos del stack ordenado y apilándolos de nuevo
     * en el stack original hasta encontrar la posición correcta para
     * el elemento actual. Repetimos este proceso hasta que todos los
     * elementos del stack original hayan sido procesados.
     */

    Deque<Integer> sortedStack = new java.util.ArrayDeque<>();

    while (!stack.isEmpty()) {
      int current = stack.pop();
      while (!sortedStack.isEmpty() && sortedStack.peek() < current) {
        stack.push(sortedStack.pop());
      }
      sortedStack.push(current);
    }
    return sortedStack;
  }
}
