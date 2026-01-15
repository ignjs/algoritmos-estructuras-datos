package com.danielblanco.algoritmosestructuras.graphs._06_excercises;

/**
 * PROBLEMA: Búsqueda en Anchura (BFS) en un Grafo.
 * * DESCRIPCIÓN:
 * Dado un grafo no dirigido y conectado que contiene V vértices, representado 
 * por una lista de adyacencia bidimensional adj[][], donde cada adj[i] representa 
 * la lista de vértices conectados al vértice i. 
 * * TAREA:
 * Realizar un recorrido de Búsqueda en Anchura (BFS) comenzando desde el vértice 0, 
 * visitando los vértices de izquierda a derecha de acuerdo con la lista de 
 * adyacencia proporcionada, y devolver una lista que contenga el recorrido BFS del grafo.
 * * NOTA: 
 * El recorrido debe realizarse en el mismo orden en que los vértices aparecen 
 * en la lista de adyacencia dada.
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class bfsOfGraph {

    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();

        ArrayList<Integer> bfsResult = new ArrayList<>();
        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new LinkedList<>();

        if (v == 0)
            return bfsResult;

        visited[0] = true;
        queue.add(0);

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();
            bfsResult.add(currentNode);
            for (Integer neighbor : adj.get(currentNode)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return bfsResult;
    }
}


