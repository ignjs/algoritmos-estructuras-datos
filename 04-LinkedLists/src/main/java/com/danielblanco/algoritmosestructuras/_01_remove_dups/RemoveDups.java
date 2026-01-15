package com.danielblanco.algoritmosestructuras._01_remove_dups;

import com.danielblanco.algoritmosestructuras._00_linkedlist.Node;

/*
 * Escribe un algoritmo para eliminar los elementos duplicados en una Lista enlazada
 *
 * Ejemplo:
 *  Input: 1->2->2->3->4->1
 *  Output: 1->2->3->4
 *
 *
 *
 * Follow-up: ¿Cuál sería tu solución si no pudieras utilizar memoria adicional?
 */
public class RemoveDups {

  /*
  * La idea es crear un array de booleanos para rastrear los valores que ya hemos visto.
  * Recorremos la lista enlazada y para cada nodo, verificamos si ya hemos visto ese valor
  * antes consultando el array. Si lo hemos visto, eliminamos el nodo actual actualizando el puntero
  * del nodo anterior. Si no lo hemos visto, marcamos ese valor como visto en el array. Si terminamos de recorrer la lista sin encontrar duplicados,
  * habremos eliminado todos los duplicados.
  */

  public void removeDups(Node head) {
    if (head == null)
      return;
    Boolean[] seen = new Boolean[128]; // Asumiendo ASCII
    Node current = head;
    Node previous = null;

    while (current != null) {
      int val = current.value;
      if (seen[val] != null && seen[val]) {
        // Duplicate found; remove it by updating the previous node's next pointer
        previous.next = current.next;
      } else {
        // Not a duplicate; mark it as seen and move the previous pointer
        seen[val] = true;
        previous = current;
      }
      current = current.next;
    }
  }
}
