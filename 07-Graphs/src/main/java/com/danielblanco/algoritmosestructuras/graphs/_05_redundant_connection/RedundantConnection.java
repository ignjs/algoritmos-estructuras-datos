package com.danielblanco.algoritmosestructuras.graphs._05_redundant_connection;

import com.danielblanco.algoritmosestructuras.graphs._00_graph_search.GraphNode;

/*
 * Dado un grafo formado tras añadir una arista entre dos nodos de un árbol, devuelve
 * la arista que puede ser eliminada para volver a formar un árbol.
 *
 * En caso de existir múltiples soluciones, devuelve la última arista del input.
 *
 * Ejemplo 1:
 *  Input: [[1,2],[1,3],[2,3]]
 *  Output: [2,3]
 *
 * Ejemplo 2:
 *  Input: [[1,2],[2,3],[3,4],[1,4],[1,5]]
 *  Output: [1,4]
 */
public class RedundantConnection {

  // ════════════════════════════════════════════════════════════════════════════════════════
  // MÉTODO PRINCIPAL: findRedundantConnection
  // ════════════════════════════════════════════════════════════════════════════════════════
  // Objetivo: Detectar la arista redundante que crea un ciclo en un árbol.
  // Algoritmo: Union-Find (Disjoint Set Union) - O(n * α(n)) ≈ O(n)
  //
  // Idea clave: Un árbol con n nodos tiene exactamente n-1 aristas.
  // Si hay n aristas, una es redundante y crea un ciclo.
  // La arista redundante conecta dos nodos que YA ESTÁN en la misma componente.
  //
  // ════════════════════════════════════════════════════════════════════════════════════════
  // BLOQUE 1: INICIALIZACIÓN - PREPARAR ESTRUCTURA UNION-FIND
  // ════════════════════════════════════════════════════════════════════════════════════════
  // Cada nodo es su propio padre inicialmente (cada uno está en su propia componente).
  // parent[i] = i significa que el nodo i es raíz de su árbol (componente aislada).
  //
  // Tamaño del array: n+1 porque los nodos están numerados del 1 al n.
  // Impacto: Establece el estado inicial donde NO HAY CONEXIONES entre nodos.
  public int[] findRedundantConnection(int[][] edges) {
    int n = edges.length;
    // ─────────────────────────────────────────────────────────────────────────────────────
    // ESTRUCTURAS AUXILIARES
    // ─────────────────────────────────────────────────────────────────────────────────────
    // parent[i] = raíz del conjunto al que pertenece el nodo i
    // Inicialmente: cada nodo es su propia raíz (componente singular)
    int[] parent = new int[n + 1];
    for (int i = 1; i <= n; i++) {
      parent[i] = i;  // Nodo i es raíz de su propio conjunto
    }

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 2: PROCESAMIENTO DE ARISTAS - DETECTAR CICLO
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Procesar cada arista en orden (importante: la última arista redundante se retorna).
    // Para cada arista (u, v):
    //   1. Buscar las raíces de u y v
    //   2. Si tienen la MISMA RAÍZ: ya están conectados → agregar esta arista crea un ciclo
    //   3. Si tienen RAÍCES DIFERENTES: conectarlos con union()
    //
    // Impacto: Detecta exactamente cuándo ocurre el ciclo (cuando se agrega la arista redundante).
    for (int[] edge : edges) {
      int u = edge[0];           // Primer nodo de la arista
      int v = edge[1];           // Segundo nodo de la arista
      
      // ────────────────────────────────────────────────────────────────────────────────────
      // DETECCIÓN DE CICLO
      // ────────────────────────────────────────────────────────────────────────────────────
      // ¿u y v YA ESTÁN EN LA MISMA COMPONENTE?
      if (find(parent, u) == find(parent, v)) {
        // SÍ → Ambos nodos ya están conectados (directa o indirectamente)
        // Agregar esta arista crearía un ciclo
        // Esta es la arista REDUNDANTE que buscamos
        return edge;
      }
      
      // NO → u y v están en componentes diferentes
      // Es seguro conectarlos sin crear ciclo
      // Realizar la unión para marcar que ahora están en la misma componente
      union(parent, u, v);
    }

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 3: RETORNO DEFAULT
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Si no se encontró arista redundante (teoricamente nunca ocurre si el input es válido)
    // Retornar array vacío como valor por defecto
    return new int[] {};
  }

  // ════════════════════════════════════════════════════════════════════════════════════════
  // FUNCIÓN AUXILIAR: find(parent, x)
  // ════════════════════════════════════════════════════════════════════════════════════════
  // Objetivo: Encontrar la RAÍZ del conjunto al que pertenece el nodo x.
  // También conocida como "operación de búsqueda" en Union-Find.
  //
  // Algoritmo: Seguir cadena de padres hasta encontrar un nodo que sea su propio padre.
  // Optimización: PATH COMPRESSION - mientras busca, hace que todos los nodos apunten
  //              directamente a la raíz (aplanamiento del árbol).
  //
  // Ejemplo:
  //   Antes: 1 → 2 → 3 → 3 (parent[1]=2, parent[2]=3, parent[3]=3)
  //   Después find(parent, 1): 1 → 3 (parent[1]=3, parent[2]=3, parent[3]=3)
  //   Raíz encontrada: 3
  //
  // Impacto: Compresión de camino mejora eficiencia de futuras búsquedas.
  // Complejidad amortizada: O(α(n)) ≈ O(1) donde α es la función inversa de Ackermann.
  private int find(int[] parent, int x) {
    // ─────────────────────────────────────────────────────────────────────────────────────
    // PATH COMPRESSION: OPTIMIZACIÓN
    // ─────────────────────────────────────────────────────────────────────────────────────
    // Si x NO ES LA RAÍZ (parent[x] != x):
    //   1. Recursivamente buscar la raíz del padre de x
    //   2. Asignar la raíz encontrada como nuevo padre de x (aplanamiento)
    if (parent[x] != x) {
      parent[x] = find(parent, parent[x]);  // Path compression: actualizar parent[x]
    }
    // Retornar la raíz (ahora x apunta directamente a ella para futuras búsquedas)
    return parent[x];
  }

  // ════════════════════════════════════════════════════════════════════════════════════════
  // FUNCIÓN AUXILIAR: union(parent, x, y)
  // ════════════════════════════════════════════════════════════════════════════════════════
  // Objetivo: UNIR DOS CONJUNTOS - conectar dos componentes diferentes.
  // También conocida como "operación de unión" en Union-Find.
  //
  // Estrategia: Encontrar raíces de x e y, luego hacer que una sea padre de la otra.
  // Esto FUSIONA COMPONENTES: todos los nodos de un conjunto ahora pertenecen al otro.
  //
  // Ejemplo:
  //   Antes: Conjunto A (raíz=1) y Conjunto B (raíz=3)
  //   union(parent, 2, 4):  (donde find(2)=1 y find(4)=3)
  //   Después: Hace que parent[1]=3, integrando todo A en B
  //
  // Impacto: Después de union(), dos nodos que estaban en componentes diferentes
  //          ahora están en la MISMA COMPONENTE, compartiendo la misma raíz.
  // Complejidad: O(α(n)) amortizada (gracias a path compression en find()).
  private void union(int[] parent, int x, int y) {
    // ─────────────────────────────────────────────────────────────────────────────────────
    // OPERACIÓN DE UNIÓN SIMPLE
    // ─────────────────────────────────────────────────────────────────────────────────────
    // 1. Encontrar raíz del conjunto de x: find(parent, x)
    // 2. Encontrar raíz del conjunto de y: find(parent, y)
    // 3. Hacer que la raíz de x apunte a la raíz de y
    //    Esto conecta los dos árboles en una sola estructura
    parent[find(parent, x)] = find(parent, y);
    // Efecto: Todos los nodos que tenían como raíz find(x) ahora tienen como raíz find(y)
  }
}
