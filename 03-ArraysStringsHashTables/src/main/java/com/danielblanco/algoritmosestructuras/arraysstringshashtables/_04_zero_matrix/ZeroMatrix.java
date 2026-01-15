package com.danielblanco.algoritmosestructuras.arraysstringshashtables._04_zero_matrix;

import java.util.Arrays;

/*
 * Dada una matriz, escribe un algoritmo para establecer ceros en la fila F y columna C si existe un
 * 0 en la celda F:C
 *
 * Ejemplo:
 *  Input: 2 1 3 0 2
 *         7 4 1 3 8
 *         4 0 1 2 1
 *         9 3 4 1 9
 *
 *  Output: 0 0 0 0 0
 *          7 0 1 0 8
 *          0 0 0 0 0
 *          9 0 4 0 9
 */
public class ZeroMatrix {

  /*
   * Lo que haria en este caso es recorrer la matriz por medio de un for anidado. El primer for para recorrer las filas y el sgundo para recorrer las columnas.
   * En cada iteracion validarias si la celda actual es igual a 0. Si es asi, marcarias la fila y la columna con true.
   * Luego, en un segundo recorrido, utilizaras estos arrays para establecer los ceros en la matriz original.
   */

  public void zeroMatrix(int[][] matrix) {
    boolean[] zeroRows = new boolean[matrix.length];
    boolean[] zeroCols = new boolean[matrix[0].length];

    // First pass: identify all rows and columns that need to be zeroed
    for (int row = 0; row < matrix.length; row++) {
      for (int col = 0; col < matrix[row].length; col++) {
        if (matrix[row][col] == 0) {
          zeroRows[row] = true;
          zeroCols[col] = true;
        }
      }
    }

    // Second pass: zero out identified rows and columns
    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[0].length; j++) {
        if (zeroRows[i] || zeroCols[j]) {
          matrix[i][j] = 0;
        }
      }
    }
  }

}
