package com.danielblanco.algoritmosestructuras.arraysstringshashtables._05_excercise;

/*
* Dado un arreglo de enteros de dos dimensiones mat[][] 
* y un número x, determina si el elemento x está presente en la matriz o no
*/
public class searchInMatrix {
    // Function to search a given integer in a matrix.
    public boolean funcMatrix(int[][] mat, int x) {
        if (mat.length == 0)
            return false;
        boolean val = false;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == x)
                    return true;
            }
        }
        return false;
    }
}
/*
* Nota: La solución tiene una complejidad de tiempo de O(n*m),
* donde n es el número de filas y m es el número de columnas de la matriz.
* La complejidad espacial es O(1) ya que no se utiliza espacio adicional
* que dependa del tamaño de la entrada.
*/
