package com.danielblanco.algoritmosestructuras._02_valid_parenthesis;

import java.util.Deque;

/*
 * Dado un String que solamente contiene los caracteres '(', ')', '{', '}', '[' y ']',
 * implementa un algoritmo para determinar si es válido.
 *
 * Ejemplo 1:
 *  Input: "([]){}"
 *  Output: true
 *
 * Ejemplo 2:
 *  Input: "({)}"
 *  Output: false
 */
public class ValidParenthesis {

  public boolean isValid(String s) {

    /*
     * La idea es usar una pila para ir almacenando los paréntesis de apertura.
     * Cada vez que encontramos un paréntesis de cierre, comprobamos si el tope
     * de la pila es el paréntesis de apertura correspondiente. Si es así, lo
     * desapilamos
     * y continuamos. Si no es así, la secuencia no es válida. Al final, si la pila
     * está vacía,
     * todos los paréntesis estaban correctamente emparejados.
     */
    Deque<Character> stack = new java.util.ArrayDeque<>();

    for (char c : s.toCharArray()) {
      if (c == '(' || c == '{' || c == '[') {
        stack.push(c);
      } else {
        if (stack.isEmpty()) {
          return false;
        }
        char top = stack.pop();
        if ((c == ')' && top != '(') ||
            (c == '}' && top != '{') ||
            (c == ']' && top != '[')) {
          return false;
        }
      }
    }

    return stack.isEmpty();
  }
}
