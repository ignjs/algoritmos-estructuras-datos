package com.danielblanco.algoritmosestructuras.graphs._04_number_of_provinces;

import com.danielblanco.algoritmosestructuras.graphs._00_graph_search.GraphNode;

/*
 * Tenemos N ciudades y queremos calcular el número de provincias existentes.
 * Una provincia la forman todas las ciudades que están conectadas entre sí.
 *
 * Ejemplo:
 *  Input:
 *
 *     a b c
 *   a 1 1 0
 *   b 1 1 0
 *   c 0 0 1
 *
 *  Output: 2
 */
public class NumberOfProvinces {

  public int numberOfProvinces(int[][] isConnected) {
    // Usamos un array para rastrear las ciudades visitadas
    boolean[] visited = new boolean[isConnected.length];
    // Contador de provincias
    int numberOfProvinces = 0;
    // Recorremos cada ciudad
    for (int i = 0; i < isConnected.length; i++) {
      // Si la ciudad no ha sido visitada, es el inicio de una nueva provincia
      if (!visited[i]) {
        // Realizamos DFS para marcar todas las ciudades conectadas
        dfs(isConnected, visited, i);
        // Incrementamos el contador de provincias
        numberOfProvinces++;
      }
    }
    // Devolvemos el número total de provincias encontradas
    return numberOfProvinces;
  }

  // DFS para marcar todas las ciudades conectadas a la ciudad 'i'
  private void dfs(int[][] isConnected, boolean[] visited, int i) {
    // Marcamos la ciudad actual como visitada
    visited[i] = true;
    // Recorremos todas las ciudades para encontrar conexiones
    for (int j = 0; j < isConnected.length; j++) {
      // Si hay una conexión y la ciudad no ha sido visitada, hacemos DFS en esa
      // ciudad
      if (isConnected[i][j] == 1 && !visited[j]) {
        // Llamada recursiva para explorar la ciudad conectada
        dfs(isConnected, visited, j);
      }
    }
  }
}
