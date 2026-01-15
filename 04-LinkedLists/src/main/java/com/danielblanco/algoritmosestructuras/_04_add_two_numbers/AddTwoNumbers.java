package com.danielblanco.algoritmosestructuras._04_add_two_numbers;

import com.danielblanco.algoritmosestructuras._00_linkedlist.Node;

/*
 * Escribe un algoritmo que realice la suma de dos listas que representan
 * dos enteros positivos. Las listas están en posición invertida.
 *
 * Ejemplo:
 *  Input: 1->2->4, 5->2->8
 *  Output: 6->4->2->1
 *  6421 + 825 = 7246
 */
public class AddTwoNumbers {

  /*
   * La idea es recorrer ambas listas simultáneamente, sumando los valores de los nodos
   * correspondientes junto con cualquier acarreo (carry) de la suma anterior.
   * Si la suma de dos dígitos más el acarreo es mayor o igual a 10, se calcula el nuevo acarreo.
   * Se crea un nuevo nodo para cada dígito del resultado y se enlaza a la lista resultante.
   * Al final, si hay un acarreo restante, se añade un nodo adicional al final de la lista.
   */

  public Node addTwoNumbers(Node list1, Node list2) {
    Node dummyHead = new Node(0);
    Node p = list1, q = list2, current = dummyHead;
    int carry = 0;

    while (p != null || q != null) {
      int x = (p != null) ? p.value : 0;
      int y = (q != null) ? q.value : 0;
      int sum = carry + x + y;
      carry = sum / 10;
      current.next = new Node(sum % 10);
      current = current.next;
      if (p != null) p = p.next;
      if (q != null) q = q.next;
    }

    if (carry > 0) {
      current.next = new Node(carry);
    }

    return dummyHead.next;
  }
}
