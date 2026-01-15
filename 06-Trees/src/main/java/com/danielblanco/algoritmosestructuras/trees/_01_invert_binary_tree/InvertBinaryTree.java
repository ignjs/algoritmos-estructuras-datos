package com.danielblanco.algoritmosestructuras.trees._01_invert_binary_tree;

import com.danielblanco.algoritmosestructuras.trees._00_binarytree.Node;

/*
 * Dada la raíz de un árbol binario, devuelve el árbol binario invertido.
 *
 * Ejemplo:
 *  Input:
 *        4
 *     2     7
 *   1   3  6  9
 *
 *  *  Output:
 *        4
 *     7     2
 *   9   6  3  1
 */
public class InvertBinaryTree {

  /*
    Caso base

    if (root == null) return null;
    Si el nodo es nulo, no hay nada que invertir → devolvemos null.
    Recursión (postorden)

    Node left = invertTree(root.left);
    Invertimos recursivamente el subárbol izquierdo y guardamos la referencia invertida en left.
    Node right = invertTree(root.right);
    Hacemos lo mismo con el subárbol derecho y lo guardamos en right.
    Intercambio (swap)

    root.left = right;
    root.right = left;
    Asignamos el subárbol invertido derecho como izquierdo y viceversa. Esto hace el reflejo en este nodo después de haber invertido sus hijos.
    Devolver

    return root;
    Retornamos la raíz del (sub)árbol ya invertido.
   */

  public Node invertTree(Node root) {
    if (root == null) return null;
    Node left = invertTree(root.left);
    Node right = invertTree(root.right);
    root.left = right;
    root.right = left;
    return root;
  }
}
