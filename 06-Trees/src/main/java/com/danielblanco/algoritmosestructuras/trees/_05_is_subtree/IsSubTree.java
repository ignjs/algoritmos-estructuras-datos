package com.danielblanco.algoritmosestructuras.trees._05_is_subtree;

import com.danielblanco.algoritmosestructuras.trees._00_binarytree.Node;

/*
 * Determina si el árbol second es subárbol del árbol first.
 *
 * Ejemplo 1:
 *  Input:
 *    first:
 *         4
 *      5     7
 *    1   3
 *  8
 *
 *    second:
 *         4
 *      2     7
 *    1   3  5
 *
 *  Output: false
 *
 * Ejemplo 2:
 *  Input:
 *    first:
 *         4
 *      5     7
 *    1   3
 *  8
 *
 *    second:
 *         5
 *      1     3
 *    8
 *
 * Output: true
 */
public class IsSubTree {

  public boolean isSubtree(Node first, Node second) {
    // Si el primer árbol es nulo, no puede contener ningún subárbol
    if (first == null) return false; 
    // Si el segundo árbol es nulo, siempre es subárbol
    if (second == null) return true;
    // Verificamos si los árboles son iguales desde el nodo actual
    return checkSubtree(first, second) || isSubtree(first.left, second) || isSubtree(first.right, second);
}

  private boolean checkSubtree(Node first, Node second) {
    // Si ambos nodos son nulos, son iguales
    if (first == null && second == null) return true;
    // Si uno de los nodos es nulo o sus valores no coinciden, no son iguales
    if (first == null || second == null) return false;
    // Si los valores de los nodos no coinciden, no son iguales
    if (first.value != second.value) return false;
    // Verificamos recursivamente los subárboles izquierdo y derecho
    return checkSubtree(first.left, second.left) && checkSubtree(first.right, second.right);
  }
}