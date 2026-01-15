package com.danielblanco.algoritmosestructuras.trees._02_list_of_depths;

import com.danielblanco.algoritmosestructuras.trees._00_binarytree.Node;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/*
 * Implementa un algoritmo que devuelva una lista enlazada con los nodos de cada nivel. Si el árbol tiene
 * N niveles debes devolver N listas enlazadas.
 *
 * Ejemplo:
 *  Input:
 *        4
 *     2     7
 *   1   3  6  9
 *
 *  Output:
 *    4
 *    2->7
 *    1->3->6->9
 */
public class ListOfDepths {

  /*
   * la idea es usar un recorrido por niveles (BFS) y en cada nivel ir guardando
   * los nodos en una lista enlazada.
   * Al finalizar cada nivel, añadimos la lista enlazada a la lista de resultados
   * y creamos una nueva lista para el siguiente nivel.
   */

  public List<LinkedList<Node>> listOfDepths(Node root) {
    List<LinkedList<Node>> result = new ArrayList<>();
    LinkedList<Node> current = new LinkedList<>();
    current.add(root);
    while (!current.isEmpty()) {
      result.add(current);
      LinkedList<Node> parents = current;
      current = new LinkedList<>();
      for (Node parent : parents) {
        if (parent.left != null) {
          current.add(parent.left);
        }
        if (parent.right != null) {
          current.add(parent.right);
        }
      }
    }
    return result;
  }
}