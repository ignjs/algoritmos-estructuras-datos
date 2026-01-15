package com.danielblanco.algoritmosestructuras.trees._06_first_common_ancestor;

import com.danielblanco.algoritmosestructuras.trees._00_binarytree.Node;

/*
 * Devuelve el primer ancestro común de dos nodos.
 *
 * Ejemplo:
 *  Input:
 *         4
 *      5     7
 *    1   3
 *  8
 *
 *  firstCommonAncestor(1, 7) = 4
 *  firstCommonAncestor(1, 4) = null
 *  firstCommonAncestor(1, 3) = 5
 *
 */
public class FirstCommonAncestor {

  // La idea es recorrer el árbol en DFS. Si encontramos uno de los nodos
  // buscados, lo retornamos.
  // Si ambos nodos son encontrados en diferentes ramas de un nodo, ese nodo
  // es el ancestro común.
  // Si ambos nodos son encontrados en la misma rama, continuamos la búsqueda
  // en esa rama.
  // Si no se encuentra ninguno de los nodos, retornamos null.
  // Al finalizar la búsqueda, si el resultado es uno de los nodos buscados,
  // significa que uno de los nodos es ancestro del otro, y según los tests,
  // en ese caso debemos devolver null.
  // Complejidad temporal: O(n)
  // Complejidad espacial: O(h) siendo h la altura del árbol (stack de llamadas)
  // en el peor caso (árbol desbalanceado), h = n.

  public Node firstCommonAncestor(Node root, Node firstNode, Node secondNode) {
    Node result = firstCommonAncestorHelper(root, firstNode, secondNode);
    // Si el resultado es exactamente uno de los nodos buscados, significa
    // que uno de los nodos es ancestro del otro; según los tests, en ese
    // caso debemos devolver null.
    if (result == firstNode || result == secondNode)
      return null;
    return result;
  }

  private Node firstCommonAncestorHelper(Node root, Node firstNode, Node secondNode) {
    if (root == null || root == firstNode || root == secondNode)
      return root;
    Node left = firstCommonAncestorHelper(root.left, firstNode, secondNode);
    Node right = firstCommonAncestorHelper(root.right, firstNode, secondNode);
    if (left != null && right != null)
      return root;
    return left != null ? left : right;
  }

}
