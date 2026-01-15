package com.danielblanco.algoritmosestructuras.graphs._06_excercises;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class bfsOfGraphTest {

    private bfsOfGraph bfsGraph;

    @BeforeEach
    public void setUp() {
        bfsGraph = new bfsOfGraph();
    }

    // Escenario 1: Grafo con un solo vértice
    @Test
    public void testSingleVertex() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> neighbors = new ArrayList<>();
        adj.add(neighbors);

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(1, result.size());
        assertEquals(Integer.valueOf(0), result.get(0));
    }

    // Escenario 2: Grafo vacío
    @Test
    public void testEmptyGraph() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(0, result.size());
    }

    // Escenario 3: Grafo lineal (cadena): 0 -> 1 -> 2 -> 3
    @Test
    public void testLinearGraph() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        ArrayList<Integer> neighbors0 = new ArrayList<>();
        neighbors0.add(1);
        adj.add(neighbors0);

        ArrayList<Integer> neighbors1 = new ArrayList<>();
        neighbors1.add(2);
        adj.add(neighbors1);

        ArrayList<Integer> neighbors2 = new ArrayList<>();
        neighbors2.add(3);
        adj.add(neighbors2);

        ArrayList<Integer> neighbors3 = new ArrayList<>();
        adj.add(neighbors3);

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(4, result.size());
        assertEquals(Integer.valueOf(0), result.get(0));
        assertEquals(Integer.valueOf(1), result.get(1));
        assertEquals(Integer.valueOf(2), result.get(2));
        assertEquals(Integer.valueOf(3), result.get(3));
    }

    // Escenario 4: Grafo con múltiples conexiones y ciclos
    @Test
    public void testGraphWithMultipleConnections() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // 0 conectado a 1 y 2
        ArrayList<Integer> neighbors0 = new ArrayList<>();
        neighbors0.add(1);
        neighbors0.add(2);
        adj.add(neighbors0);

        // 1 conectado a 0 y 3
        ArrayList<Integer> neighbors1 = new ArrayList<>();
        neighbors1.add(0);
        neighbors1.add(3);
        adj.add(neighbors1);

        // 2 conectado a 0 y 3
        ArrayList<Integer> neighbors2 = new ArrayList<>();
        neighbors2.add(0);
        neighbors2.add(3);
        adj.add(neighbors2);

        // 3 conectado a 1 y 2
        ArrayList<Integer> neighbors3 = new ArrayList<>();
        neighbors3.add(1);
        neighbors3.add(2);
        adj.add(neighbors3);

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(4, result.size());
        assertEquals(Integer.valueOf(0), result.get(0));
        // El primer nivel: 1 y 2 (en ese orden según la adyacencia)
        assertEquals(Integer.valueOf(1), result.get(1));
        assertEquals(Integer.valueOf(2), result.get(2));
        // El segundo nivel: 3 (visitado desde 1)
        assertEquals(Integer.valueOf(3), result.get(3));
    }

    // Escenario 5: Grafo en forma de árbol binario
    @Test
    public void testBinaryTreeGraph() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // 0 conectado a 1 y 2
        ArrayList<Integer> neighbors0 = new ArrayList<>();
        neighbors0.add(1);
        neighbors0.add(2);
        adj.add(neighbors0);

        // 1 conectado a 3 y 4
        ArrayList<Integer> neighbors1 = new ArrayList<>();
        neighbors1.add(3);
        neighbors1.add(4);
        adj.add(neighbors1);

        // 2 conectado a 5 y 6
        ArrayList<Integer> neighbors2 = new ArrayList<>();
        neighbors2.add(5);
        neighbors2.add(6);
        adj.add(neighbors2);

        // 3, 4, 5, 6 sin conexiones
        adj.add(new ArrayList<>());
        adj.add(new ArrayList<>());
        adj.add(new ArrayList<>());
        adj.add(new ArrayList<>());

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(7, result.size());
        assertEquals(Integer.valueOf(0), result.get(0));
        assertEquals(Integer.valueOf(1), result.get(1));
        assertEquals(Integer.valueOf(2), result.get(2));
        assertEquals(Integer.valueOf(3), result.get(3));
        assertEquals(Integer.valueOf(4), result.get(4));
        assertEquals(Integer.valueOf(5), result.get(5));
        assertEquals(Integer.valueOf(6), result.get(6));
    }

    // Escenario 6: Grafo con vértices aislados (solo accesibles desde 0)
    @Test
    public void testGraphWithOrderPreservation() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // 0 conectado a 2, 1, 3 (en ese orden específico)
        ArrayList<Integer> neighbors0 = new ArrayList<>();
        neighbors0.add(2);
        neighbors0.add(1);
        neighbors0.add(3);
        adj.add(neighbors0);

        // Otros vértices sin conexiones
        adj.add(new ArrayList<>());
        adj.add(new ArrayList<>());
        adj.add(new ArrayList<>());

        ArrayList<Integer> result = bfsGraph.bfs(adj);

        assertEquals(4, result.size());
        assertEquals(Integer.valueOf(0), result.get(0));
        // Debe respetar el orden de la lista de adyacencia: 2, 1, 3
        assertEquals(Integer.valueOf(2), result.get(1));
        assertEquals(Integer.valueOf(1), result.get(2));
        assertEquals(Integer.valueOf(3), result.get(3));
    }
}
