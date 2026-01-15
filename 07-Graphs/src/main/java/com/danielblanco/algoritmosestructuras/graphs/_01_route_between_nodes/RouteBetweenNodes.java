package com.danielblanco.algoritmosestructuras.graphs._01_route_between_nodes;

import com.danielblanco.algoritmosestructuras.graphs._00_graph_search.Graph;
import com.danielblanco.algoritmosestructuras.graphs._00_graph_search.GraphNode;
import com.danielblanco.algoritmosestructuras.graphs._00_graph_search.GraphNodeStatus;

/*
 * Dado un grafo dirigido y dos nodos, determina si hay un camino start-end
 *
 * Ejemplo: (Matriz de adyacencia que hemos visto en la teoría):
 *
 *  	 0 1 2 3 4
 *
 *  0	 0 0 0 0 0
 *  1	 0 0 0 0 0
 *  2	 0 1 0 0 0
 *  3	 0 0 1 0 0
 *  4	 0 1 0 1 0
 *
 * isRouteBetween(2, 4) = false
 * isRouteBetween(3, 1) = true
 * isRouteBetween(0, 1) = false
 * isRouteBetween(0, 0) = true
 */
public class RouteBetweenNodes {

  public boolean isRouteBetween(Graph g, GraphNode start, GraphNode end) {
    // si el nodo de inicio es igual al nodo final, hay un camino
    if (start == end) return true;
    // sino marcar el nodo como visitado
    start.status = GraphNodeStatus.Visiting;
    // recorrer todos los nodos adyacentes no visitados
    for (GraphNode neighbor : start.adjacents.values()) {
      // si alguno de los nodos adyacentes tiene el estado no visitado,
      // llamar recursivamente a la función
      if (neighbor.status == GraphNodeStatus.Unvisited) {
        // si la llamada recursiva devuelve true, devolver true
        if (isRouteBetween(g, neighbor, end)) {
          return true;
        }
      }
    }
    // si no se ha encontrado el nodo final, marcar el nodo de inicio como visitado
    start.status = GraphNodeStatus.Visited;
    // si no se ha encontrado el nodo final, devolver false
    return false;
  }
}
