package com.danielblanco.algoritmosestructuras.arraysstringshashtables._03_group_anagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Un anagrama es una palabra creada a partir de la reordenación de las letras de otra palabra. Ej: saco - caso
 * Dado un array de strings, devuelve los anagramas agrupados. Cualquier orden es válido.
 *
 * Ejemplo:
 *  Input: words = ["saco", "arresto", "programa", "rastreo", "caso"].
 *  Output: [["saco", "caso"], ["arresto", "rastreo"], ["programa"]].
 */
public class GroupAnagrams {

  /*
   * Segun mi entendimiento, lo que ubiese hecho es recorrer el array de words, validando antes que no fuese null.
   * Luego ubiese creado un metodo que me permita ordenar alfabeticamente la letras de la palabra. 
   * Una vez ordenada, ubiese consultado en mi lista si el hash de la palabra ya existia.
   * Si existia, ubiese agregado la palabra a la lista correspondiente. Si no existia, ubiese creado una nueva lista.
   *
   * La complejidad de este enfoque es O(n * k log k), donde n es el número de palabras y k es la longitud máxima de una palabra. Esto se debe a que estamos ordenando cada palabra.
   */

  public List<List<String>> groupAnagrams(String[] words) {
    Map<String, List<String>> anagramMap = new HashMap<>();
    for (String word : words) {
      String key = sortChars(word);
      anagramMap.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
    }
    return new ArrayList<>(anagramMap.values());
  }

  private String sortChars(String s) {
    if (s == null)
      return null;
    char[] arr = s.toCharArray();
    Arrays.sort(arr);
    return new String(arr);
  }

}
