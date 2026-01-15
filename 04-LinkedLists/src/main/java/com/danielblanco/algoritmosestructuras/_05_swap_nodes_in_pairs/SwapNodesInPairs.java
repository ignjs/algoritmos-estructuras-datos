package com.danielblanco.algoritmosestructuras._05_swap_nodes_in_pairs;

import com.danielblanco.algoritmosestructuras._00_linkedlist.Node;

/*
 * Escribe un algoritmo que intercambie parejas de nodos adyacentes sin
 * modificar el valor interno de los nodos.
 *
 * Ejemplo:
 *  Input: 1->2->4->6->8
 *  Output: 2->1->6->4->8
 */
public class SwapNodesInPairs {

  /*
   * La idea es utilizar un nodo ficticio (dummy) para simplificar la lógica de intercambio.
   * Recorremos la lista enlazada en pares de nodos.
   * Para cada par, ajustamos los punteros para intercambiar los nodos.
   * Continuamos este proceso hasta llegar al final de la lista.
   * Al final, devolvemos el siguiente nodo del nodo ficticio, que es la cabeza de la lista modificada.
   */

  public Node swapNodesInPairs(Node head) {
    Node dummy = new Node(0);
    dummy.next = head;
    Node current = dummy;

    while (current.next != null && current.next.next != null) {
      Node first = current.next;
      Node second = current.next.next;

      // Intercambiar los nodos
      first.next = second.next;
      second.next = first;
      current.next = second;

      // Mover el puntero actual dos nodos adelante
      current = first;
    }

    return dummy.next;
  }
}
