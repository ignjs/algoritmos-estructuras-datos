package com.danielblanco.algoritmosestructuras.graphs._03_build_order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/*
 * Dada una lista de proyectos y las dependencias entre ellos, devuelve un orden de
 * compilación válido para dichos proyectos.
 *
 * La lista de dependencias es una lista de pares de strings (a, b), que indican que el
 * proyecto b depende del a (el a debe ser compilado con antelación).
 *
 * Ejemplo 1:
 *  Input:
 *    projects: a, b, c, d
 *    dependencies: [(a, b), (a, c), (a, d), (c, b), (d, b), (d, c)] --> esto podria representarse como un grafo dirigido
 *  Output: a, d, c, b
 *
 * Ejemplo2:
 *  Input:
 *    projects: a, b, c, d
 *    dependencies: [(a, b), (b, c), (c, d), (d, a)]
 *  Output: Lanza excepción. No se puede construir ya que se forma un ciclo.
 *
 */
public class BuildOrder {

  // Para resolver este problema, el enfoque estándar es utilizar el Ordenamiento
  // Topológico de un Grafo Acíclico Dirigido (DAG).
  public List<String> buildOrder(String[] projects, String[][] dependencies) {
    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 1: DECLARACIÓN DE ESTRUCTURAS DE DATOS
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Se utilizan dos estructuras principales para representar el problema:
    //
    // 1. grafo (Map<String, List<String>>):
    //    - Representa una LISTA DE ADYACENCIA del grafo dirigido.
    //    - Clave: nombre del proyecto (nodo)
    //    - Valor: lista de proyectos que dependen de este (aristas salientes)
    //    - Ejemplo: grafo.get("a") = ["b", "c"] significa que "b" y "c" dependen de "a"
    //    - UTILIDAD: Permite saber qué proyectos se desbloquean cuando compilamos uno.
    //
    // 2. gradoEntrada (Map<String, Integer>):
    //    - Almacena el GRADO DE ENTRADA de cada nodo (número de dependencias).
    //    - Inicialmente: cuántos proyectos debe compilar antes de este.
    //    - Se decrementa conforme se compilan sus dependencias.
    //    - Cuando llega a 0: el proyecto está LISTO para compilarse (sin bloqueos).
    //    - UTILIDAD: Identificar rápidamente qué proyectos pueden compilarse ahora.
    Map<String, List<String>> grafo = new HashMap<>();
    Map<String, Integer> gradoEntrada = new HashMap<>();

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 2: INICIALIZACIÓN - PREPARAR LA BASE
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Objetivo: Crear entrada para cada proyecto en ambas estructuras de datos.
    // Esto establece el estado inicial antes de procesar las dependencias.
    //
    // - Para cada proyecto: crear una lista vacía en el grafo (no tiene dependientes aún).
    // - Para cada proyecto: inicializar grado de entrada en 0 (aún no hay dependencias).
    // Impacto: Garantiza que podemos acceder a cualquier proyecto sin excepciones NullPointer.
    for (String p : projects) {
      grafo.put(p, new ArrayList<>());      // Crear lista vacía de dependientes
      gradoEntrada.put(p, 0);               // Asumir sin dependencias inicialmente
    }

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 3: CONSTRUIR EL GRAFO - MAPEAR LAS DEPENDENCIAS
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Objetivo: Convertir la lista de dependencias en una representación de grafo.
    // Aquí es donde CAPTURAMOS LA INFORMACIÓN CRÍTICA del problema.
    //
    // Para cada dependencia (anterior → siguiente):
    //   - "anterior" es el proyecto que DEBE compilarse primero
    //   - "siguiente" depende de "anterior" (debe compilarse después)
    //
    // Acciones:
    //   1. Agregar "siguiente" a la lista de dependientes de "anterior" en el grafo
    //      → Esto registra: cuando "anterior" se compile, "siguiente" puede procesarse
    //   2. Incrementar el grado de entrada de "siguiente"
    //      → Esto cuenta: cuántas dependencias debe esperar "siguiente"
    //
    // Ejemplo: dep = ["a", "b"] significa "b depende de a"
    //   - grafo["a"] recibe "b" → ahora sabe que "b" está esperando
    //   - gradoEntrada["b"] += 1 → ahora "b" tiene 1 dependencia más
    //
    // Impacto en resultado: Define el ORDEN PARCIAL entre proyectos.
    for (String[] dep : dependencies) {
      String anterior = dep[0];      // Proyecto que se compila primero
      String siguiente = dep[1];     // Proyecto dependiente
      grafo.get(anterior).add(siguiente);                                    // Registrar en adyacencia
      gradoEntrada.put(siguiente, gradoEntrada.get(siguiente) + 1);         // Contar dependencia
    }

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 4: IDENTIFICAR PUNTOS DE PARTIDA - ENCONTRAR EL INICIO
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Objetivo: Encontrar todos los proyectos que PUEDEN COMPILARSE AHORA.
    // Son los proyectos sin dependencias (grado de entrada = 0).
    //
    // Lógica: Un proyecto sin dependencias es un NODO FUENTE en el grafo.
    // Estos son nuestros puntos de partida para el ordenamiento topológico.
    //
    // Se usa una COLA (BFS) para procesar estos proyectos:
    //   - FIFO: primero en entrar, primero en salir
    //   - Esto garantiza procesamiento ordenado y facilita exploración por niveles
    //
    // Impacto en resultado: INICIALIZA el proceso de compilación.
    // Sin esto, no sabríamos por dónde empezar.
    Queue<String> cola = new LinkedList<>();
    for (String p : projects) {
      if (gradoEntrada.get(p) == 0) {  // ¿Este proyecto no tiene dependencias?
        cola.add(p);                     // Sí → agregarlo a la cola para procesar primero
      }
    }

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 5: PROCESAMIENTO PRINCIPAL - GENERAR EL ORDEN (KAHN'S ALGORITHM)
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Objetivo: Construir el orden de compilación procesando la cola de proyectos.
    // Este es el CORAZÓN del algoritmo: Kahn's Algorithm (BFS para topología).
    //
    // Estrategia: Dos fases por cada proyecto procesado.
    // Impacto en resultado: CONSTRUYE la solución, proyecto por proyecto.
    List<String> orden = new ArrayList<>();
    while (!cola.isEmpty()) {
      // ─────────────────────────────────────────────────────────────────────────────────────
      // FASE 1: PROCESAR UN PROYECTO SIN DEPENDENCIAS
      // ─────────────────────────────────────────────────────────────────────────────────────
      // Tomar el primer proyecto de la cola (que no tiene dependencias)
      String actual = cola.poll();
      // Agregarlo al orden final (este es un proyecto que PUEDE compilarse ahora)
      orden.add(actual);
      // EFECTO: Simulamos que "actual" ya fue compilado

      // ─────────────────────────────────────────────────────────────────────────────────────
      // FASE 2: ACTUALIZAR ESTADO DE DEPENDIENTES
      // ─────────────────────────────────────────────────────────────────────────────────────
      // Ahora que "actual" está compilado, actualizar proyectos que esperaban por él
      for (String vecino : grafo.get(actual)) {
        // Reducir el contador de dependencias de este vecino
        // (una de sus dependencias ya fue satisfecha)
        gradoEntrada.put(vecino, gradoEntrada.get(vecino) - 1);
        
        // ¿Este vecino ahora está LISTO para compilarse?
        // (es decir, todas sus dependencias fueron satisfechas)
        if (gradoEntrada.get(vecino) == 0) {
          // Sí → agregarlo a la cola para procesarse después
          // Esto desencadena una reacción en cadena: proyectos se desbloquean
          cola.add(vecino);
        }
      }
      // EFECTO: Preparamos el siguiente batch de proyectos que pueden compilarse
    }
    // RESULTADO al terminar el bucle: "orden" contiene todos los proyectos compilables

    // ════════════════════════════════════════════════════════════════════════════════════════
    // BLOQUE 6: VALIDACIÓN - DETECTAR DEPENDENCIAS CIRCULARES
    // ════════════════════════════════════════════════════════════════════════════════════════
    // Objetivo: Verificar si el problema es RESOLUBLE o hay un CICLO IMPOSIBLE.
    //
    // Lógica:
    // - Si procesamos TODOS los proyectos → el problema es resoluble (DAG válido)
    // - Si quedan proyectos sin procesar → hay un CICLO (dependencia circular)
    //
    // ¿Por qué funciona?
    // En un ciclo, siempre hay al menos un proyecto que:
    //   - Nunca tiene grado 0 (porque algo depende de él, y depende indirectamente de sí)
    //   - Nunca entra en la cola
    //   - Nunca se agrega a "orden"
    //
    // Ejemplo de ciclo: a → b → c → a
    //   - Ninguno alcanza grado 0
    //   - orden.size() < projects.length
    //   - Detectamos el problema y lanzamos excepción
    //
    // Impacto en resultado: GARANTIZA que el resultado es válido o falla claramente.
    if (orden.size() != projects.length) {
      // No procesamos todos los proyectos → hay un ciclo no resoluble
      throw new RuntimeException("Error: Existe una dependencia circular.");
    }

    return orden;
  }
}