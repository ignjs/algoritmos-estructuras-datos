package com.danielblanco.algoritmosestructuras.trees._04_validate_bst;

import com.danielblanco.algoritmosestructuras.trees._00_binarytree.Node;

/*
 * Determina si un árbol binario es un árbol binario de búsqueda válido:
 *  - El subárbol izquierdo de un nodo contiene solamente nodos <= que él.
 *  - El subárbol derecho de un nodo contiene solamente nodos > que él.
 *  - Ambos subárboles deben ser a su vez árboles binarios de búsqueda.
 *
 * Ejemplo 1:
 *  Input:
 *         4
 *      5     7
 *    1   3
 *  8
 *
 *  Output: false
 *
 * Ejemplo 2:
 *  Input:
 *         4
 *      2     7
 *    1   3  5
 *
 *  Output: true
 */
public class ValidateBST {

  /*
   * la idea es recorrer el árbol en DFS, manteniendo los valores mínimos y
   * máximos permitidos
   * para cada nodo. Inicialmente, no hay restricciones (min y max son null).
   * A medida que descendemos por el árbol, actualizamos estos valores:
   * - Para el subárbol izquierdo, el valor máximo permitido es el valor del nodo
   * padre.
   * - Para el subárbol derecho, el valor mínimo permitido es el valor del nodo
   * padre.
   * Si en algún momento encontramos un nodo que viola estas restricciones,
   * retornamos false.
   * Si llegamos a un nodo nulo, significa que hemos llegado al final de una rama
   * sin violaciones,
   * por lo que retornamos true.
   */

  public boolean isValidBST(Node root) {
    return isValidBST(root, null, null);
  }

  private boolean isValidBST(Node node, Integer min, Integer max) {
    if (node == null) return true;
    if ((min != null && node.value <= min) || (max != null && node.value > max)) return false;
    return isValidBST(node.left, min, node.value) && isValidBST(node.right, node.value, max);
  }
}
