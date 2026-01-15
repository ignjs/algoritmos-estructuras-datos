package com.danielblanco.algoritmosestructuras._02_merge__two_sorted_lists;

import java.util.Collections;

import com.danielblanco.algoritmosestructuras._00_linkedlist.Node;

/*
 * Escribe un algoritmo para combinar dos listas enlazadas simples ordenadas.
 * El resultado debe ser una única lista enlazada ordenada. Devuelve su head.
 *
 * Ejemplo:
 *  Input: 1->2->4->6, 2->3->5
 *  Output: 1->2->2->3->4->5->6
 */
public class MergeTwoSortedLists {

  /*
    * La idea es utilizar un nodo ficticio (dummy) para simplificar la lógica de combinación.
    * Recorremos ambas listas enlazadas comparando los valores de los nodos actuales.
    * Añadimos el nodo con el valor más pequeño a la lista combinada y avanzamos en esa lista.
    * Continuamos este proceso hasta que lleguemos al final de una de las listas.
    * Finalmente, añadimos cualquier nodo restante de la otra lista a la lista combinada.
    * Al final, devolvemos el siguiente nodo del nodo ficticio, que es la cabeza de la lista combinada.
   */

  public Node mergeTwoLists(Node list1, Node list2) {
    if (list1 == null || list2 == null) return null;
    Node dummy = new Node(Integer.MIN_VALUE);
    Node current = dummy;
    while (list1 != null && list2 != null){
      if (list1.value <= list2.value) {
        current.next = list1;
        list1 = list1.next;
      } else {
        current.next = list2;
        list2 = list2.next;
      }
      current = current.next;
    }
    current.next = (list1 != null) ? list1 : list2;
    return dummy.next;
  }
}
