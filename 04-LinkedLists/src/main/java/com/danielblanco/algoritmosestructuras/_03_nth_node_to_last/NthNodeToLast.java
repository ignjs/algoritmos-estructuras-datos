package com.danielblanco.algoritmosestructuras._03_nth_node_to_last;

import java.util.Map;

import com.danielblanco.algoritmosestructuras._00_linkedlist.Node;

/*
 * Dada una lista enlazada simple y un valor N, devuelve el nodo N empezando por el final
 *
 * Ejemplo:
 *  Input: 1->2->4->6, 2
 *  Output: 4
 */
public class NthNodeToLast {

  public Node nthNodeToLast(Node head, int n) {
    if (head == null || n < 1) return null;
    Map <Node, Integer> nodeIndexMap = new java.util.HashMap<Node, Integer>();
    Node current = head;
    int index = 0;
    while (current != null) {
      nodeIndexMap.put(current, index);
      current = current.next;
      index++;
    }
    int totalNodes = index;
    int targetIndex = totalNodes - n;
    for (Map.Entry<Node, Integer> entry : nodeIndexMap.entrySet()) {
      if (entry.getValue() == targetIndex) {
        return entry.getKey();
      }
    }
    return null;
  }
}
