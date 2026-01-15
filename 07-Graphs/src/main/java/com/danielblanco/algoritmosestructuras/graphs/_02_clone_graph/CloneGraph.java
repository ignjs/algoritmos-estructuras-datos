package com.danielblanco.algoritmosestructuras.graphs._02_clone_graph;

import java.util.List;
import java.util.Map;
import java.util.Queue;

/*
 * Devuelve una copia profunda (clon) de un grafo conexo y no dirigido. Puedes
 * utilizar la clase Node que se ve a continuación, más simple que Graph.
 *
 * Ejemplo:
 *  Input: Nodo de grafo conexo y no dirigido (desde él se puede llegar a los demás)
 *  Output: Un clon de ese grafo (nuevos Nodos, no las mismas referencias).
 */
public class CloneGraph {

  public class Node {
    public int val;
    public List<Node> neighbors;
  }

  public Node cloneGraph(Node node) {
    // si el nodo es null, devolver null
    if (node == null) return null;
    // sino, crear un mapa para almacenar los nodos clonados
    Map<Node, Node> map = new java.util.HashMap<>();
    // y crear una cola para el recorrido BFS
    Queue<Node> queue = new java.util.LinkedList<>();
    // crear el nodo clon inicial
    Node clonedNode = new Node();
    // asignar el valor del nodo original al nodo clon
    clonedNode.val = node.val;
    // añadir el nodo original y el nodo clon al mapa
    map.put(node, clonedNode);
    // añadir el nodo original a la cola
    queue.add(node);
    // mientras la cola no esté vacía
    while (!queue.isEmpty()) {
      // sacar un nodo de la cola
      Node current = queue.poll();
      // recorrer todos sus vecinos
      for(Node neighbor : current.neighbors){
        // si el vecino no está en el mapa, crear un nodo clon y añadirlo al mapa y a la cola
        if (!map.containsKey(neighbor)){
          map.put(neighbor, new Node());
          queue.add(neighbor);
        }
        // sino asignar el valor del vecino al nodo clon correspondiente
        map.get(neighbor).val = neighbor.val;
      }
    }
    // una vez clonados todos los nodos, asignar los vecinos a cada nodo clon
    for (Node originalNode : map.keySet()) {
      // asignar los vecinos al nodo clon correspondiente
      Node cloned = map.get(originalNode);
      // inicializar la lista de vecinos
      cloned.neighbors = new java.util.ArrayList<>();
      // por cada vecino del nodo original
      for (Node neighbor : originalNode.neighbors) {
        // añadir el vecino clonado a la lista de vecinos del nodo clon
        cloned.neighbors.add(map.get(neighbor));
      }
    }
    // devolver el nodo clon correspondiente al nodo original
    return clonedNode;
  }
}
