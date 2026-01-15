package com.danielblanco.algoritmosestructuras.arraysstringshashtables._01_is_unique;

/*
 * Dado un método que recibe una String, comprobar si todos los caracteres son únicos o no.
 *
 * isUnique("abcde") => true;
 * isUnique("abcded") => false;
 */
public class IsUnique {

  /*
    * La idea es crear un array de booleanos para rastrear los caracteres que ya hemos visto.
    * Recorremos la cadena y para cada carácter, verificamos si ya hemos visto ese carácter
    * antes consultando el array. Si lo hemos visto, devolvemos false. Si no, marcamos ese carácter
    * como visto en el array. Si terminamos de recorrer la cadena sin encontrar caracteres duplicados,
    * devolvemos true.
   */

  public boolean isUnique(String s) {
    Boolean[] charSet = new Boolean[128]; // Asumiendo ASCII
    for (int i = 0; i < s.length(); i++) {
      int val = s.charAt(i);
      if (charSet[val] != null && charSet[val]) {
        return false;
      }
      charSet[val] = true;
    }
    return true;
  }
}
